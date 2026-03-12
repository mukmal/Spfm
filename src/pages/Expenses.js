import { useEffect, useState } from "react";
import api from "../api/axios";

const Expenses = () => {
  const [expenses, setExpenses] = useState([]);
  const [categories, setCategories] = useState([]);
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);

  const [form, setForm] = useState({
    title: "",
    amount: "",
    category: "",
    date: "",
  });

  const [filters, setFilters] = useState({
    category: "",
    startDate: "",
    endDate: "",
  });

  const fetchExpenses = async () => {
    let query = `/expenses?page=${page}&size=5`;

    if (filters.category) query += `&category=${filters.category}`;
    if (filters.startDate) query += `&startDate=${filters.startDate}`;
    if (filters.endDate) query += `&endDate=${filters.endDate}`;

    const response = await api.get(query);
    setExpenses(response.data.data.content);
    setTotalPages(response.data.data.totalPages);
  };

  const fetchCategories = async () => {
    const response = await api.get("/categories");
    setCategories(response.data.data);
  };

  useEffect(() => {
  fetchExpenses();
}, [page, filters.category, filters.startDate, filters.endDate]);

  useEffect(() => {
    fetchCategories();
  }, []);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleAdd = async (e) => {
  e.preventDefault();

  if (!form.title || !form.amount || !form.category || !form.date) {
    alert("All fields are required");
    return;
  }

  try {
    await api.post("/expenses", {
      ...form,
      amount: Number(form.amount),
    });

    setForm({ title: "", amount: "", category: "", date: "" });
    fetchExpenses();
  } catch (error) {
    console.log("Backend error:", error.response?.data);
    
    alert(error.response?.data?.message || "Failed to add expense");
  }
};

  const handleDelete = async (id) => {
    await api.delete(`/expenses/${id}`);
    fetchExpenses();
  };

  return (
    <div className="container mt-4">
      <h2>Expenses</h2>

      {/* Add Expense Form */}
      <form onSubmit={handleAdd} className="row g-2 mb-4">
        <div className="col-md-3">
          <input
            className="form-control"
            name="title"
            placeholder="Title"
            value={form.title}
            onChange={handleChange}
          />
        </div>

        <div className="col-md-2">
          <input
            type="number"
            className="form-control"
            name="amount"
            placeholder="Amount"
            value={form.amount}
            onChange={handleChange}
          />
        </div>

        <div className="col-md-2">
          <select
            className="form-control"
            name="category"
            value={form.category}
            onChange={handleChange}
          >
            <option value="">Select Category</option>
            {categories.map((cat) => (
              <option key={cat.id} value={cat.name}>
  {cat.name}
</option>
            ))}
          </select>
        </div>

        <div className="col-md-3">
          <input
            type="date"
            className="form-control"
            name="date"
            value={form.date}
            onChange={handleChange}
          />
        </div>

        <div className="col-md-2">
          <button className="btn btn-primary w-100">Add</button>
        </div>
      </form>

      {/* Filters */}
      <div className="row mb-3">
        <div className="col-md-3">
          <select
            className="form-control"
            onChange={(e) => {
  setPage(0);
  setFilters((prev) => ({
    ...prev,
    category: e.target.value,
  }));
}}
          >
            <option value="">Filter by Category</option>
            {categories.map((cat) => (
              <option key={cat.id}>{cat.name}</option>
            ))}
          </select>
        </div>

        <div className="col-md-3">
          <input
            type="date"
            className="form-control"
            onChange={(e) => {
  setPage(0);
  setFilters((prev) => ({
    ...prev,
    startDate: e.target.value,
  }));
}}
          />
        </div>

        <div className="col-md-3">
          <input
            type="date"
            className="form-control"
            onChange={(e) => {
  setPage(0);
  setFilters((prev) => ({
    ...prev,
    startDate: e.target.value,
  }));
}}
          />
        </div>
      </div>

      {/* Expense Table */}
      <table className="table table-bordered">
        <thead>
          <tr>
            <th>Title</th>
            <th>Amount</th>
            <th>Category</th>
            <th>Date</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {expenses.map((exp) => (
            <tr key={exp.id}>
              <td>{exp.title}</td>
              <td>₹ {exp.amount}</td>
              <td>{exp.category}</td>
              <td>{exp.date}</td>
              <td>
                <button
                  className="btn btn-danger btn-sm"
                  onClick={() => handleDelete(exp.id)}
                >
                  Delete
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* Pagination */}
      <div className="d-flex justify-content-center">
        {[...Array(totalPages).keys()].map((p) => (
          <button
            key={p}
            className={`btn btn-sm mx-1 ${
              p === page ? "btn-primary" : "btn-outline-primary"
            }`}
            onClick={() => setPage(p)}
          >
            {p + 1}
          </button>
        ))}
      </div>
    </div>
  );
};

export default Expenses;