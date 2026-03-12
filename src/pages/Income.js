import { useEffect, useState } from "react";
import api from "../api/axios";

const Income = () => {

  const [title, setTitle] = useState("");
  const [amount, setAmount] = useState("");
  const [category, setCategory] = useState("");
  const [date, setDate] = useState("");
  const [incomes, setIncomes] = useState([]);

  const fetchIncome = async () => {
    const res = await api.get("/income/1");
    setIncomes(res.data);
  };

  useEffect(() => {
    fetchIncome();
  }, []);

  const addIncome = async () => {
    await api.post("/income", {
      userId: 1,
      title,
      amount,
      category,
      date
    });

    fetchIncome();
  };

  return (
    <div className="container mt-4">

      <h2>Income</h2>

      <input placeholder="Title"
        onChange={(e)=>setTitle(e.target.value)} />

      <input placeholder="Amount"
        onChange={(e)=>setAmount(e.target.value)} />

      <input placeholder="Category"
        onChange={(e)=>setCategory(e.target.value)} />

      <input type="date"
        onChange={(e)=>setDate(e.target.value)} />

      <button onClick={addIncome}>Add</button>

      <hr/>

      <ul>
        {incomes.map(i => (
          <li key={i.id}>
            {i.title} - ₹{i.amount}
          </li>
        ))}
      </ul>

    </div>
  );
};

export default Income;