import { useState, useEffect } from "react";
import api from "../api/axios";

const Friends = () => {

  const [friends, setFriends] = useState([]);
  const [name, setName] = useState("");
  const [mobile, setMobile] = useState("");

  const [transactions, setTransactions] = useState([]);
  
  const [friendId, setFriendId] = useState("");
  const [amount, setAmount] = useState("");
  const [paidAmount, setPaidAmount] = useState("");
  const [type, setType] = useState("GIVEN");
  const [dueDate, setDueDate] = useState("");

  const userId = 1;

  // ---------------- FETCH FRIENDS ----------------

  const fetchFriends = async () => {
    try {
      const res = await api.get(`/friends/${userId}`);
      setFriends(res.data);
    } catch (error) {
      console.error("Error fetching friends:", error);
    }
  };


  const fetchTransactions = async () => {

  const res = await api.get(`/friends/transactions/${userId}`);

  setTransactions(res.data);
};

  useEffect(() => {
    fetchFriends();
      fetchTransactions();
  }, []);



  


  // ---------------- ADD FRIEND ----------------

  const addFriend = async () => {
    try {

      await api.post("/friends", {
        userId,
        name,
        mobile
      });

      setName("");
      setMobile("");

      fetchFriends();

    } catch (error) {
      console.error("Error adding friend:", error);
    }
  };

  // ---------------- ADD TRANSACTION ----------------

  const addTransaction = async () => {
    try {

  await api.post("/friends/transaction", {
        friendId,
        amount,
        paidAmount,
        type,
        dueDate
      });

      alert("Transaction Added");

        fetchTransactions();

      setAmount("");
      setPaidAmount("");
      setDueDate("");

    } catch (error) {
      console.error("Transaction error:", error);
    }
  };

  return (
    <div className="container mt-4">

      <h2>Friend Money Tracker</h2>

      <hr />

      {/* ADD FRIEND */}

      <h4>Add Friend</h4>

      <div className="row mb-4">

        <div className="col">
          <input
            className="form-control"
            placeholder="Friend Name"
            value={name}
            onChange={(e)=>setName(e.target.value)}
          />
        </div>

        <div className="col">
          <input
            className="form-control"
            placeholder="Mobile Number"
            value={mobile}
            onChange={(e)=>setMobile(e.target.value)}
          />
        </div>

        <div className="col">
          <button
            className="btn btn-success"
            onClick={addFriend}
          >
            Add Friend
          </button>
        </div>

      </div>

      {/* ADD TRANSACTION */}

      <h4>Record Given / Taken Money</h4>

      <div className="row mb-4">

        <div className="col">

          <select
            className="form-control"
            value={friendId}
            onChange={(e)=>setFriendId(e.target.value)}
          >

            <option value="">Select Friend</option>

            {friends.map(f => (
              <option key={f.id} value={f.id}>
                {f.name}
              </option>
            ))}

          </select>

        </div>

        <div className="col">
          <input
            className="form-control"
            placeholder="Amount"
            value={amount}
            onChange={(e)=>setAmount(e.target.value)}
          />
        </div>

        <div className="col">
          <input
            className="form-control"
            placeholder="Paid Amount"
            value={paidAmount}
            onChange={(e)=>setPaidAmount(e.target.value)}
          />
        </div>

        <div className="col">

          <select
            className="form-control"
            value={type}
            onChange={(e)=>setType(e.target.value)}
          >
            <option value="GIVEN">Given</option>
            <option value="TAKEN">Taken</option>
          </select>

        </div>

        <div className="col">
          <input
            type="date"
            className="form-control"
            value={dueDate}
            onChange={(e)=>setDueDate(e.target.value)}
          />
        </div>

        <div className="col">
          <button
            className="btn btn-primary"
            onClick={addTransaction}
          >
            Save
          </button>
        </div>

      </div>


      <h4 className="mt-5">Friend Transactions</h4>

<table className="table table-bordered">

<thead>

<tr>
<th>Friend</th>
<th>Type</th>
<th>Total</th>
<th>Paid</th>
<th>Remaining</th>
<th>Due Date</th>
</tr>

</thead>

<tbody>

{transactions.map(t => {

  const remaining = t.amount - t.paidAmount;

  return (

<tr key={t.id}>

<td>{t.friendName}</td>
<td>{t.type}</td>
<td>₹{t.amount}</td>
<td>₹{t.paidAmount}</td>
<td>₹{remaining}</td>
<td>{t.dueDate}</td>

</tr>

  );

})}

</tbody>

</table>

    </div>
  );
};

export default Friends;