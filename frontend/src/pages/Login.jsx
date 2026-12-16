import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { findUser, setCurrentUser } from "../utils/auth";

export default function Login() {
  const navigate = useNavigate();
  const [form, setForm] = useState({ role: "", email: "", password: "" });
  const [status, setStatus] = useState(null);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  function handleSubmit(e) {
    e.preventDefault();
    if (!form.role) {
      setStatus({ type: "error", text: "Please select whether you're logging in as an Employee or Manager." });
      return;
    }
    const user = findUser(form.email.trim(), form.password);
    if (!user || user.role !== form.role) {
      setStatus({ type: "error", text: "Invalid credentials for the selected role." });
      return;
    }
    setCurrentUser(user);
    navigate(user.role === "manager" ? "/dashboard-manager" : "/dashboard-employee");
  }

  return (
    <main>
      <section aria-labelledby="login-heading">
        <h2 id="login-heading">Log In</h2>
        <form onSubmit={handleSubmit} noValidate>
          <div>
            <label htmlFor="role">I am logging in as</label>
            <select id="role" name="role" value={form.role} onChange={handleChange} required>
              <option value="">Select role</option>
              <option value="employee">Employee</option>
              <option value="manager">Manager</option>
            </select>
          </div>
          <div>
            <label htmlFor="email">Email address</label>
            <input type="email" id="email" name="email" value={form.email} onChange={handleChange} required />
          </div>
          <div>
            <label htmlFor="password">Password</label>
            <input type="password" id="password" name="password" value={form.password} onChange={handleChange} required minLength={6} />
          </div>
          <button type="submit">Log In</button>
          {status && <p className={`form-status ${status.type}`} role="status">{status.text}</p>}
        </form>
        <p className="form-note">
          New employee? <Link to="/register">Create an account</Link>.<br />
          Demo accounts — Employee: jean.claude@example.com / stock123 &middot;
          Manager: manager@imsportal.rw / manager123
        </p>
      </section>
    </main>
  );
}
