export default function Home() {
  return (
    <main>
      <section aria-labelledby="welcome-heading">
        <h2 id="welcome-heading">Welcome</h2>
        <p>IMS Portal is a web-based Inventory Management System that helps an
          organization keep an accurate, auditable record of its stock. This is the
          React version, built as a single-page app with client-side routing.</p>
      </section>

      <section aria-labelledby="features-heading">
        <h2 id="features-heading">Key Features</h2>
        <ul className="programs">
          <li><div className="position-info">
            <h3>Real-Time Stock Tracking</h3>
            <p>See the current quantity of every product, calculated from recorded stock plus all approved movements.</p>
          </div></li>
          <li><div className="position-info">
            <h3>Approval Workflow</h3>
            <p>Employees submit stock-in and stock-out requests; managers approve or reject them before stock levels change.</p>
          </div></li>
          <li><div className="position-info">
            <h3>Low-Stock Alerts</h3>
            <p>Products that fall to their reorder level are flagged automatically so managers can restock in time.</p>
          </div></li>
        </ul>
      </section>
    </main>
  );
}
