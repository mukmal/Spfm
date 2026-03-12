import { useState, useEffect } from "react";
import api from "../api/axios";

const Budgets = () => {

  const [budgets, setBudgets] = useState([]);
  const [category, setCategory] = useState("");
  const [limit, setLimit] = useState("");

  const userId = 1;

  const fetchBudgets = async () => {
  const res = await api.get(`/budgets/summary/${userId}`);
  setBudgets(res.data);
};

  useEffect(() => {
    fetchBudgets();
  }, []);

  const addBudget = async () => {

    const today = new Date();

    await api.post("/budgets", {
      userId,
      category,
      monthlyLimit: limit,
      month: today.getMonth() + 1,
      year: today.getFullYear()
    });

    setCategory("");
    setLimit("");

    fetchBudgets();
  };

  return (

    <div className="container mt-4">

      <h2>Budget Planning</h2>

      <div className="row mb-4">

        <div className="col">
          <input
            className="form-control"
            placeholder="Category"
            value={category}
            onChange={(e) => setCategory(e.target.value)}
          />
        </div>

        <div className="col">
          <input
            type="number"
            className="form-control"
            placeholder="Monthly Limit"
            value={limit}
            onChange={(e) => setLimit(e.target.value)}
          />
        </div>

        <div className="col">
          <button
            className="btn btn-success"
            onClick={addBudget}
          >
            Add Budget
          </button>
        </div>

      </div>

      <table className="table table-bordered">

<thead>
<tr>
<th>Category</th>
<th>Limit</th>
<th>Spent</th>
<th>Remaining</th>
<th>Usage</th>
</tr>
</thead>

<tbody>

{budgets.map((b,index) => (

<tr key={index}>
<td>{b.category}</td>
<td>₹{b.limit}</td>
<td>₹{b.spent}</td>
<td>₹{b.remaining}</td>
<td>{b.percentage.toFixed(1)}%</td>
</tr>

))}

</tbody>

</table>

    </div>
  );
};

export default Budgets;