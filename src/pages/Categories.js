import { useEffect, useState } from "react";
import api from "../api/axios";

const Categories = () => {
  const [categories, setCategories] = useState([]);
  const [name, setName] = useState("");

  const fetchCategories = async () => {
    const response = await api.get("/categories");
    setCategories(response.data.data);
  };

  useEffect(() => {
    fetchCategories();
  }, []);

  const handleAdd = async (e) => {
    e.preventDefault();

    await api.post(`/categories?name=${name}`);
    setName("");
    fetchCategories();
  };

  return (
    <div className="container mt-4">
      <h2>Categories</h2>

      <form onSubmit={handleAdd} className="mb-3">
        <input
          className="form-control mb-2"
          value={name}
          onChange={(e) => setName(e.target.value)}
          placeholder="Category name"
        />
        <button className="btn btn-primary">Add Category</button>
      </form>

      <ul className="list-group">
        {categories.map((cat) => (
          <li key={cat.id} className="list-group-item">
            {cat.name}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default Categories;