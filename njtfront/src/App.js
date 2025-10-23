import logo from './logo.svg';
import './App.css';  
import Pocetna from './pages/Pocetna';
import { Footer } from './components/Footer'; 
import { Routes, Route, BrowserRouter } from "react-router-dom";
import Login from './pages/Login';
import Register from './pages/Register';
import ForgotPassword from './pages/ForgotPassword';
import ResetPassword from './pages/ResetPassword';
import Navbar from './components/Navbar';
import ProtectedRoute from './components/ProtectedRoute';

import AdminOrdersPage from './pages/AdminOrdersPage';
import MyOrdersPage from './pages/MyOrdersPage'; 
import CartPage from './pages/CartPage';
import ProductsPage from './pages/ProductsPage'; 
import ProductsPanelPage from './pages/ProductsPage'; 

import { useEffect, useState } from 'react';

function App() {
  const [cart, setCart] = useState(() => {
    try {
      return JSON.parse(localStorage.getItem("cart")) || [];
    } catch {
      return [];
    }
  });

  useEffect(() => {
    localStorage.setItem("cart", JSON.stringify(cart));
  }, [cart]);

  //Dobijamo trenutno ulogovanog korisnika iz localStorage
  const [korisnikId, setKorisnikId] = useState(null);

  useEffect(() => {
    try {
      const me = JSON.parse(localStorage.getItem("me"));
      if (me && me.id) {
        setKorisnikId(me.id);
      }
    } catch (e) {
      console.error("Ne mogu da procitam localStorage.me", e);
    }
  }, []);

  const addToCart = (p) => setCart([...cart, p]);

  return (
    <BrowserRouter>
      <Navbar />
      <Routes>
        <Route path="/" element={<Pocetna korisnikId={korisnikId} />} />

        <Route path="/uredjaji" element={
          <ProtectedRoute>
            <ProductsPage addToCart={addToCart} />
          </ProtectedRoute>
        } />

        <Route path="/paneli" element={
          <ProtectedRoute>
            <ProductsPanelPage addToCart={addToCart} />
          </ProtectedRoute>
        } />

        <Route path="/login" element={<Login onSuccess={() => window.location.href='/'} />} />
        <Route path="/register" element={<Register onSuccess={() => window.location.href='/'} />} />

        <Route path="/forgot" element={<ForgotPassword />} />
        <Route path="/reset" element={<ResetPassword />} />

        <Route path="/admin/narudzbine" element={
          <ProtectedRoute>
            <AdminOrdersPage />
          </ProtectedRoute>
        } />

        <Route path="/korpa" element={
          <CartPage cart={cart} setCart={setCart} korisnikId={korisnikId} />
        } />

        <Route path="/racuni" element={
          <ProtectedRoute>
            <MyOrdersPage />
          </ProtectedRoute>
        } />
      </Routes>

      <Footer />
    </BrowserRouter>
  );
}

export default App;
