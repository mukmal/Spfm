
import { BrowserRouter, Routes, Route } from "react-router-dom";
import "bootstrap/dist/css/bootstrap.min.css";

import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import Expenses from "./pages/Expenses";
import Profile from "./pages/Profile";
import Categories from "./pages/Categories";
import Income from "./pages/Income";
import Accounts from "./pages/Accounts";
import Friends from "./pages/Friends";
import Budgets from "./pages/Budgets";
import { Link } from "react-router-dom";

import ProtectedRoute from "./components/ProtectedRoute";
import Navbar from "./components/Navbar";


function App() {
  return (
    
      <BrowserRouter>






        <Routes>

          {/* Public Routes */}
          <Route path="/" element={<Login />} />
          <Route path="/register" element={<Register />} />
          
          {/* Income */} 
          <Route
  path="/income"
  element={
    <ProtectedRoute>
      <>
        <Navbar />
        <Income />
      </>
    </ProtectedRoute>
  }
/>


          {/* Dashboard */}
          <Route
            path="/dashboard"
            element={
              <ProtectedRoute>
                <>
                  <Navbar />
                  <Dashboard />
                </>
              </ProtectedRoute>
            }
          />

          {/* Expenses */}
          <Route
            path="/expenses"
            element={
              <ProtectedRoute>
                <>
                  <Navbar />
                  <Expenses />
                </>
              </ProtectedRoute>
            }
          />

          {/* Profile */}
          <Route
            path="/profile"
            element={
              <ProtectedRoute>
                <>
                  <Navbar />
                  <Profile />
                </>
              </ProtectedRoute>
            }
          />

          {/* Categories */}
          <Route
            path="/categories"
            element={
              <ProtectedRoute>
                <>
                  <Navbar />
                  <Categories />
                </>
              </ProtectedRoute>
            }
          />

        {/* Accounts */}

          <Route
 path="/accounts"
 element={
   <ProtectedRoute>
     <>
       <Navbar />
       <Accounts />
     </>
   </ProtectedRoute>
 }
/>


          {/* Friends */}
          <Route
 path="/friends"
 element={
   <ProtectedRoute>
     <>
       <Navbar />
       <Friends />
     </>
   </ProtectedRoute>
 }
/>


          {/* Budgets */}   
                <Route
          path="/budgets"
          element={
            <ProtectedRoute>
              <>
                <Navbar />
                <Budgets />
              </>
            </ProtectedRoute>
          }
        />

      

        </Routes>

        
      </BrowserRouter>
    
  );
}

export default App;

