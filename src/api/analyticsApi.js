import axios from "axios";

const API_URL = "http://localhost:8080/api/analytics";

const getAuthHeader = () => {
  const token = localStorage.getItem("token");

  return {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  };
};

// Category summary
export const getCategorySummary = () => {
  return axios.get(`${API_URL}/category-summary`, getAuthHeader());
};