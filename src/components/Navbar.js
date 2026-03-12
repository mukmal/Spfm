import { useContext, useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { AuthContext } from "../context/AuthContext";
import api from "../api/axios";

import { ThemeContext } from "../context/ThemeContext";

const Navbar = () => {
  const { logout } = useContext(AuthContext);
  const navigate = useNavigate();

  const { darkMode, setDarkMode } = useContext(ThemeContext);

  const [user, setUser] = useState(null);

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const response = await api.get("/users/profile");
        setUser(response.data.data);
      } catch (error) {
        console.log(error);
      }
    };

    fetchProfile();
  }, []);

  const handleLogout = () => {
    logout();
    navigate("/");
  };

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark px-4">
      <Link className="navbar-brand" to="/dashboard">
        SPFM
      </Link>

      <div className="collapse navbar-collapse">
        <ul className="navbar-nav me-auto">

          <li className="nav-item">
            <Link className="nav-link" to="/dashboard">
              Dashboard
            </Link>
          </li>

          <li className="nav-item">
            <Link className="nav-link" to="/expenses">
              Expenses
            </Link>
          </li>

          {user?.role === "ROLE_ADMIN" && (
            <li className="nav-item">
              <Link className="nav-link" to="/categories">
                Categories
              </Link>
            </li>
          )}

          <li className="nav-item">
            <Link className="nav-link" to="/profile">
              Profile
            </Link>
          </li>

          <li className="nav-item">
  <Link className="nav-link" to="/income">Income</Link>
</li>

<li className="nav-item">
  <Link className="nav-link" to="/accounts">
    Accounts
  </Link>
</li>

<li className="nav-item">
  <Link className="nav-link" to="/friends">
    Friends
  </Link>
</li>


<li className="nav-item">
  <Link className="nav-link" to="/budgets">
    Budgets
  </Link>
</li>

        </ul>



        <button
  className="btn btn-secondary me-2"
  onClick={() => setDarkMode(!darkMode)}
>
  {darkMode ? "Switch to Light Mode" : "Switch to Dark Mode"}
</button>



          <span className="text-white me-3">
  {user?.name}
</span>



<button
  className="btn btn-outline-light"
  onClick={handleLogout}
>
  Logout
</button>




    
      </div>
    </nav>
  );
};

export default Navbar;