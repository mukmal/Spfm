import { useState, useEffect } from "react";
import api from "../api/axios";

const Accounts = () => {

  const [accounts,setAccounts] = useState([]);
  const [name,setName] = useState("");
  const [type,setType] = useState("");
  const [balance,setBalance] = useState("");

  const fetchAccounts = async () => {
    const res = await api.get("/accounts/1");
    setAccounts(res.data);
  };

  useEffect(()=>{
    fetchAccounts();
  },[]);

  const addAccount = async () => {

    await api.post("/accounts",{
      userId:1,
      accountName:name,
      accountType:type,
      balance:balance
    });

    fetchAccounts();
  };

  return (
    <div className="container mt-4">

      <h2>Accounts</h2>

      <input placeholder="Account Name"
        onChange={(e)=>setName(e.target.value)} />

      <input placeholder="Type (BANK/CASH)"
        onChange={(e)=>setType(e.target.value)} />

      <input placeholder="Balance"
        onChange={(e)=>setBalance(e.target.value)} />

      <button onClick={addAccount}>Add</button>

      <hr/>

      {accounts.map(a => (
        <div key={a.id}>
          {a.accountName} - ₹{a.balance}
        </div>
      ))}

    </div>
  )
}

export default Accounts