import { Link } from "react-router-dom";
import { getCurrentUser } from "../utils/auth";
import { getProducts } from "../utils/products";
import { getAllMovements, getEffectiveQuantity, badgeClass } from "../utils/movements";

export default function DashboardEmployee() {
  const user = getCurrentUser();
  const movements = getAllMovements();
  const products = getProducts();
  const mine = movements.filter((m) => m.employeeEmail.toLowerCase() === user.email.toLowerCase());

  return (
    <main>
      <section aria-labelledby="dash-heading">
        <div className="dashboard-header">
          <h2 id="dash-heading">Welcome, {user.fullName}</h2>
          <Link to="/record-movement" className="form-note">Record a stock movement &rarr;</Link>
        </div>

        <h2>Current Stock Levels</h2>
        <div className="table-scroll">
          <table>
            <thead><tr><th>Product</th><th>Category</th><th>Quantity</th><th>Status</th></tr></thead>
            <tbody>
              {products.map((p) => {
                const qty = getEffectiveQuantity(p, movements);
                const low = qty <= p.reorderLevel;
                return (
                  <tr key={p.id}>
                    <td>{p.name}</td>
                    <td>{p.category}</td>
                    <td>{qty}</td>
                    <td><span className={`badge badge-${low ? "low-stock" : "in-stock"}`}>{low ? "Low stock" : "In stock"}</span></td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>

        <h2>My Movements</h2>
        <div className="table-scroll">
          <table>
            <thead><tr><th>Product</th><th>Type</th><th>Qty</th><th>Date</th><th>Status</th></tr></thead>
            <tbody>
              {mine.length === 0 ? (
                <tr><td colSpan="5">No movements yet. <Link to="/record-movement">Record one</Link>.</td></tr>
              ) : (
                mine.map((m) => (
                  <tr key={m.id}>
                    <td>{m.productName}</td>
                    <td>{m.type}</td>
                    <td>{m.quantity}</td>
                    <td>{m.date}</td>
                    <td><span className={badgeClass(m.status)}>{m.status}</span></td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
      </section>
    </main>
  );
}
