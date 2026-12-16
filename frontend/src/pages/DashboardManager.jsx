import { useState } from "react";
import { Link } from "react-router-dom";
import { getProducts } from "../utils/products";
import { getAllMovements, updateMovementStatus, isLowStock, MOVEMENT_STATUSES } from "../utils/movements";

export default function DashboardManager() {
  const [movements, setMovements] = useState(() => getAllMovements());
  const products = getProducts();

  const lowStock = products.filter((p) => isLowStock(p, movements)).length;
  const pending = movements.filter((m) => m.status === "Pending").length;

  function handleStatusChange(id, newStatus) {
    updateMovementStatus(id, newStatus);
    setMovements(getAllMovements());
  }

  return (
    <main>
      <section aria-labelledby="dash-heading">
        <div className="dashboard-header">
          <h2 id="dash-heading">Manager Dashboard</h2>
          <Link to="/products" className="form-note">Manage products &rarr;</Link>
        </div>

        <div className="stat-row">
          <div className="stat-card"><span className="stat-number">{products.length}</span><span className="stat-label">Products</span></div>
          <div className="stat-card"><span className="stat-number">{lowStock}</span><span className="stat-label">Low stock</span></div>
          <div className="stat-card"><span className="stat-number">{pending}</span><span className="stat-label">Pending approvals</span></div>
        </div>

        <h2>Stock Movements</h2>
        <p className="form-note">Approve or reject each request from the dropdown — stock levels update instantly.</p>
        <div className="table-scroll">
          <table>
            <thead><tr><th>Employee</th><th>Product</th><th>Type</th><th>Qty</th><th>Date</th><th>Decision</th></tr></thead>
            <tbody>
              {movements.map((m) => (
                <tr key={m.id}>
                  <td>{m.employeeName}</td>
                  <td>{m.productName}</td>
                  <td>{m.type}</td>
                  <td>{m.quantity}</td>
                  <td>{m.date}</td>
                  <td>
                    <select className="status-select" value={m.status} onChange={(e) => handleStatusChange(m.id, e.target.value)}>
                      {MOVEMENT_STATUSES.map((s) => <option key={s} value={s}>{s}</option>)}
                    </select>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>
    </main>
  );
}
