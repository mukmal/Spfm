import axios from "./axios";

export const getDashboardSummary = () => {
  return axios.get("/expenses/dashboard/summary");
};

export const getRecentExpenses = () => {
  return axios.get("/expenses?page=0&size=5");
};

export const getMonthlySummary = () => {
  return axios.get("/expenses/monthly-summary");
};