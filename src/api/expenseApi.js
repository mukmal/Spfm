import axios from "axios";

const API_URL = "http://localhost:8080/api/expenses";

// Get token from localStorage
const getAuthHeader = () => {
  const token = localStorage.getItem("token");

  return {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  };
};

// Get expenses (paginated)
export const getExpenses = (page = 0, size = 5) => {
  return axios.get(`${API_URL}?page=${page}&size=${size}`, getAuthHeader());
};

// Add expense
export const addExpense = (expense) => {
  return axios.post(API_URL, expense, getAuthHeader());
};

// Update expense
export const updateExpense = (id, expense) => {
  return axios.put(`${API_URL}/${id}`, expense, getAuthHeader());
};

// Delete expense
export const deleteExpense = (id) => {
  return axios.delete(`${API_URL}/${id}`, getAuthHeader());
};

// Monthly summary
export const getMonthlySummary = () => {
  return axios.get(`${API_URL}/summary/monthly`, getAuthHeader());
};

export const getRecentExpenses = async () => {
  const response = await axios.get("/expenses?page=0&size=5");
  return response.data;
};