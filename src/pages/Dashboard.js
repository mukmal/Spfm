import { exportExpensesToExcel } from "../utils/exportExcel";

import { useEffect, useState } from "react";
import { Container, Row, Col, Card, Table } from "react-bootstrap";

import { 
  getDashboardSummary, 
  getRecentExpenses, 
  getMonthlySummary 
} from "../api/dashboardApi";

import { Pie, Line, Bar } from "react-chartjs-2";

import {
  Chart as ChartJS,
  ArcElement,
  LineElement,
  BarElement,
  CategoryScale,
  LinearScale,
  PointElement,
  Tooltip,
  Legend
} from "chart.js";



ChartJS.register(
  ArcElement,
  LineElement,
  BarElement,
  CategoryScale,
  LinearScale,
  PointElement,
  Tooltip,
  Legend
);


function Dashboard() {

  
  const [totalExpense, setTotalExpense] = useState(0);
  const [expenseCount, setExpenseCount] = useState(0);
  const [recentExpenses, setRecentExpenses] = useState([]);
  const [categoryData, setCategoryData] = useState([]);
  const [dailyTrend, setDailyTrend] = useState([]);
  const [monthlyData, setMonthlyData] = useState([]);
  const [topCategory, setTopCategory] = useState(null);

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    try {


      const summaryRes = await getDashboardSummary();
      const summaryData = summaryRes.data.data;

      setTotalExpense(summaryData.totalThisMonth || 0);
      setExpenseCount(summaryData.totalToday || 0);

      setCategoryData(summaryData.categoryBreakdown || []);
      const categories = summaryData.categoryBreakdown || [];

if (categories.length > 0) {
  const top = categories.reduce((prev, current) =>
    prev.total > current.total ? prev : current
  );
  setTopCategory(top);
}

      setDailyTrend(summaryData.dailyTrend || []);

      const monthlyRes = await getMonthlySummary();

const breakdown = monthlyRes.data.data.categoryBreakdown;

const formattedMonthlyData = Object.keys(breakdown).map((key) => ({
  month: key,
  total: breakdown[key]
}));

setMonthlyData(formattedMonthlyData);

      const expenseRes = await getRecentExpenses();
      setRecentExpenses(expenseRes.data.data.content);

    } catch (error) {
      console.error("Dashboard error:", error);
    }
  };

  const pieData = {
  labels: categoryData.map(c => c.category),
  datasets: [
    {
      label: "Category Spending",
      data: categoryData.map(c => c.total),
      backgroundColor: [
        "#FF6384",
        "#36A2EB",
        "#FFCE56",
        "#4BC0C0",
        "#9966FF",
        "#FF9F40"
      ],
      borderWidth: 1
    }
  ]
};
const lineData = {
  labels: dailyTrend.map(d => d.date),
  datasets: [
    {
      label: "Daily Spending",
      data: dailyTrend.map(d => d.total),
      borderColor: "#36A2EB",
      backgroundColor: "rgba(54,162,235,0.2)",
      tension: 0.4,
      fill: true
    }
  ]
};
const chartOptions = {
  responsive: true,
  plugins: {
    legend: {
      position: "top"
    }
  }
};

const barData = {
  labels: monthlyData.map(m => m.month),
  datasets: [
    {
      label: "Monthly Spending",
      data: monthlyData.map(m => m.total),
      backgroundColor: "#4BC0C0"
    }
  ]
};

  return (
  <Container className="mt-4 p-4 rounded">

    

    <h2 className="mb-4">Dashboard</h2>

    {/* ROW 1 */}
    <Row className="mb-4">

      <Col md={6}>
        <Card className="text-white bg-danger h-100">
          <Card.Body>
            <Card.Title>Total Expense (This Month)</Card.Title>
            <h3>₹ {totalExpense}</h3>
          </Card.Body>
        </Card>
      </Col>

      <Col md={6}>
        <Card className="text-white bg-primary h-100">
          <Card.Body>
            <Card.Title>Today's Spending</Card.Title>
            <h3>₹ {expenseCount}</h3>
          </Card.Body>
        </Card>
      </Col>

    </Row>


    {/* ROW 2 */}
    <Row className="mb-4">

      <Col md={4}>
        <Card className="bg-success text-white h-100">
          <Card.Body>
            <Card.Title>Top Spending Category</Card.Title>

            {topCategory ? (
              <>
                <h4>{topCategory.category}</h4>
                <p>₹ {topCategory.total}</p>
              </>
            ) : (
              <p>No data</p>
            )}

          </Card.Body>
        </Card>
      </Col>

      <Col md={4}>
        <Card className="bg-warning text-dark h-100">
          <Card.Body>
            <Card.Title>Today's Insight</Card.Title>
            <p>You spent ₹ {expenseCount} today</p>
          </Card.Body>
        </Card>
      </Col>

      <Col md={4}>
        <Card>
          <Card.Body>
            <Card.Title>Recent Expenses Trend</Card.Title>
            <Line data={lineData} options={chartOptions} />
          </Card.Body>
        </Card>
      </Col>

    </Row>


    {/* ROW 3 */}
    <Row className="mb-4">

      <Col md={6}>
        <Card>
          <Card.Body>
            <Card.Title>Category Breakdown</Card.Title>
            <Pie data={pieData} options={chartOptions} />
          </Card.Body>
        </Card>
      </Col>

      <Col md={6}>
        <Card>
          <Card.Body>
            <Card.Title>Monthly Expense Overview</Card.Title>
            <Bar data={barData} />
          </Card.Body>
        </Card>
      </Col>

    </Row>


    {/* ROW 4 */}
    <Row>

      <Col md={12}>
        <Card>
          <Card.Body>

            <div className="d-flex justify-content-end mb-2">
              <button
                className="btn btn-success"
                onClick={() => exportExpensesToExcel(recentExpenses)}
              >
                Download Excel Report
              </button>
            </div>

            <Card.Title>Recent Expenses</Card.Title>

            <Table striped bordered hover className="table">
              <thead>
                <tr>
                  <th>Title</th>
                  <th>Category</th>
                  <th>Amount</th>
                  <th>Date</th>
                </tr>
              </thead>

              <tbody>
                {recentExpenses.length === 0 ? (
                  <tr>
                    <td colSpan="4" className="text-center">
                      No Expenses Found
                    </td>
                  </tr>
                ) : (
                  recentExpenses.map((expense) => (
                    <tr key={expense.id}>
                      <td>{expense.title}</td>
                      <td>{expense.categoryName}</td>
                      <td>₹ {expense.amount}</td>
                      <td>{expense.date}</td>
                    </tr>
                  ))
                )}
              </tbody>

            </Table>

          </Card.Body>
        </Card>
      </Col>

    </Row>

  </Container>
);
}

export default Dashboard;
