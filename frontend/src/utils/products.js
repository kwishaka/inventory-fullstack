export const CATEGORIES = ["Electronics", "Furniture", "Stationery", "Other"];

const SEED_PRODUCTS = [
  { id: 1, name: "Office Chairs", category: "Furniture", supplier: "Kigali Office Supplies", quantity: 50, reorderLevel: 15 },
  { id: 2, name: "Laptops", category: "Electronics", supplier: "TechHub Rwanda", quantity: 25, reorderLevel: 10 },
  { id: 3, name: "Printer Paper (Reams)", category: "Stationery", supplier: "PaperWorld Ltd", quantity: 200, reorderLevel: 50 },
  { id: 4, name: "Desk Lamps", category: "Furniture", supplier: "Kigali Office Supplies", quantity: 8, reorderLevel: 10 }
];

export function getProducts() {
  const stored = localStorage.getItem("inventoryProducts");
  if (stored) return JSON.parse(stored);
  localStorage.setItem("inventoryProducts", JSON.stringify(SEED_PRODUCTS));
  return SEED_PRODUCTS;
}

export function saveProduct(product) {
  const list = getProducts();
  list.push(product);
  localStorage.setItem("inventoryProducts", JSON.stringify(list));
}

export function deleteProduct(id) {
  localStorage.setItem("inventoryProducts", JSON.stringify(getProducts().filter((p) => p.id !== id)));
}
