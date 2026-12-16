import { Routes, Route } from "react-router-dom";
import Nav from "./components/Nav";
import Footer from "./components/Footer";
import ProtectedRoute from "./components/ProtectedRoute";
import Home from "./pages/Home";
import About from "./pages/About";
import Contact from "./pages/Contact";
import Login from "./pages/Login";
import Register from "./pages/Register";
import RecordMovement from "./pages/RecordMovement";
import DashboardEmployee from "./pages/DashboardEmployee";
import DashboardManager from "./pages/DashboardManager";
import ManageProducts from "./pages/ManageProducts";

export default function App() {
  return (
    <>
      <Nav />
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/about" element={<About />} />
        <Route path="/contact" element={<Contact />} />
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
        <Route path="/record-movement" element={<ProtectedRoute role="employee"><RecordMovement /></ProtectedRoute>} />
        <Route path="/dashboard-employee" element={<ProtectedRoute role="employee"><DashboardEmployee /></ProtectedRoute>} />
        <Route path="/dashboard-manager" element={<ProtectedRoute role="manager"><DashboardManager /></ProtectedRoute>} />
        <Route path="/products" element={<ProtectedRoute role="manager"><ManageProducts /></ProtectedRoute>} />
      </Routes>
      <Footer />
    </>
  );
}
