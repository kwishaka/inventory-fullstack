import { useState } from "react";
import { getProducts, saveProduct, deleteProduct, CATEGORIES } from "../utils/products";
import { getAllMovements, getEffectiveQuantity } from "../utils/movements";

const initial = { name: "", category: "", supplier: "", quantity: "", reorderLevel: "" };

export default function ManageProducts() {
  const [products, setProducts] = useState(() => getProducts());
  const movements = getAllMovements();
  const [form, setForm] = useState(initial);
  const [errors, setErrors] = useState({});
  const [status, setStatus] = useState(null);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });
  const isWhole = (v) => v !== "" && Number.isInteger(Number(v)) && Number(v) >= 0;

  function validate() {
    const next = {};
    if (form.name.trim().length < 2) next.name = "Please enter a product name.";
    if (!form.category) next.category = "Please select a category.";
    if (form.supplier.trim().length < 2) next.supplier = "Please enter a supplier.";
    if (!isWhole(form.quantity)) next.quantity = "Quantity must be a whole number (0 or more).";
    if (!isWhole(form.reorderLevel)) next.reorderLevel = "Reorder level must be a whole number (0 or more).";
    return next;
  }

  function handleSubmit(e) {
    e.preventDefault();
    const next = validate();
    setErrors(next);
    if (Object.keys(next).length > 0) {
      setStatus({ type: "error", text: "Please fix the errors above." });
      return;
    }
    saveProduct({
      id: Date.now(),
      name: form.name.trim(),
      category: form.category,
      supplier: form.supplier.trim(),
      quantity: Number(form.quantity),
      reorderLevel: Number(form.reorderLevel)
    });
    setProducts(getProducts());
    setForm(initial);
    setStatus({ type: "success", text: "Product added." });
  }

  function handleDelete(id) {
    deleteProduct(id);
    setProducts(getProducts());
  }

  return (
    <main>
      <section aria-labelledby="products-heading">
        <h2 id="products-heading">Product Catalog</h2>
        <div className="table-scroll">
          <table>
            <thead>
              <tr><th>Product</th><th>Category</th><th>Supplier</th><th>Qty</th><th>Reorder at</th><th>Status</th><th></th></tr>
            </thead>
            <tbody>
              {products.map((p) => {
                const qty = getEffectiveQuantity(p, movements);
                const low = qty <= p.reorderLevel;
                return (
                  <tr key={p.id}>
                    <td>{p.name}</td>
                    <td>{p.category}</td>
                    <td>{p.supplier}</td>
                    <td>{qty}</td>
                    <td>{p.reorderLevel}</td>
                    <td><span className={`badge badge-${low ? "low-stock" : "in-stock"}`}>{low ? "Low stock" : "In stock"}</span></td>
                    <td><button type="button" className="button-danger" onClick={() => handleDelete(p.id)}>Remove</button></td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>
      </section>

      <section aria-labelledby="add-heading">
        <h2 id="add-heading">Add a Product</h2>
        <form onSubmit={handleSubmit} noValidate>
          <div>
            <label htmlFor="name">Product name</label>
            <input type="text" id="name" name="name" value={form.name} onChange={handleChange} required />
            <small className="field-error">{errors.name}</small>
          </div>
          <div>
            <label htmlFor="category">Category</label>
            <select id="category" name="category" value={form.category} onChange={handleChange} required>
              <option value="">Select category</option>
              {CATEGORIES.map((c) => <option key={c} value={c}>{c}</option>)}
            </select>
            <small className="field-error">{errors.category}</small>
          </div>
          <div>
            <label htmlFor="supplier">Supplier</label>
            <input type="text" id="supplier" name="supplier" value={form.supplier} onChange={handleChange} required />
            <small className="field-error">{errors.supplier}</small>
          </div>
          <div>
            <label htmlFor="quantity">Starting quantity</label>
            <input type="number" id="quantity" name="quantity" min="0" step="1" value={form.quantity} onChange={handleChange} required />
            <small className="field-error">{errors.quantity}</small>
          </div>
          <div>
            <label htmlFor="reorderLevel">Reorder level</label>
            <input type="number" id="reorderLevel" name="reorderLevel" min="0" step="1" value={form.reorderLevel} onChange={handleChange} required />
            <small className="field-error">{errors.reorderLevel}</small>
          </div>
          <button type="submit">Add Product</button>
          {status && <p className={`form-status ${status.type}`} role="status">{status.text}</p>}
        </form>
      </section>
    </main>
  );
}
