import { NavLink, useNavigate } from "react-router-dom";
import { getCurrentUser, logout } from "../utils/auth";

export default function Nav() {
  const navigate = useNavigate();
  const user = getCurrentUser();

  function handleLogout(e) {
    e.preventDefault();
    logout();
    navigate("/login");
  }

  return (
    <header className="site-header">
      <div className="header-inner">
        <h1>IMS Portal (React)</h1>
        <nav className="main-nav" aria-label="Main navigation">
          <ul>
            <li><NavLink to="/" end>Home</NavLink></li>
            <li><NavLink to="/about">About</NavLink></li>
            <li><NavLink to="/contact">Contact</NavLink></li>
            <li><a href="/time.php">Server Time</a></li>
            {user?.role === "employee" && <li><NavLink to="/record-movement">Record Movement</NavLink></li>}
            {user?.role === "manager" && <li><NavLink to="/products">Products</NavLink></li>}
            {!user && <li><NavLink to="/login">Login</NavLink></li>}
            {user && (
              <li>
                <NavLink to={user.role === "manager" ? "/dashboard-manager" : "/dashboard-employee"}>Dashboard</NavLink>
              </li>
            )}
            {user && <li><a href="#" onClick={handleLogout}>Logout</a></li>}
          </ul>
        </nav>
      </div>
    </header>
  );
}
