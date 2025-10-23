import React, { useEffect, useState } from "react";
import http from "../api/http";
import "../css/shop.css";

const ProductsPage = ({ addToCart }) => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    setLoading(true);
    http.get("/paneli")
      .then((res) => {
        console.log("Podaci sa backend-a:", res.data);
        const data = Array.isArray(res.data) ? res.data : [];
        setProducts(
          data.map((x) => ({
            id: x.id,
            naziv: x.naziv ?? "",
            cena: x.cena ?? 0,
            opis: x.opis ?? "",
            slikaUrl: x.slikaUrl ?? "",
          }))
        );
        setError("");
      })
      .catch((err) => {
        console.error("Greška pri učitavanju proizvoda:", err);
        setError("Ne mogu da učitam proizvode sa servera.");
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <p>Učitavanje proizvoda...</p>;
  if (error) return <p style={{ color: "red" }}>{error}</p>;
  if (products.length === 0) return <p>Nema dostupnih proizvoda.</p>;

  return (
    <div className="dishes-grid">
      {products.map((p) => (
        <div key={p.id} className="dish">
          <img
            src={
              p.slikaUrl.trim() !== ""
                ? p.slikaUrl.trim() 
                : "https://via.placeholder.com/300x200?text=No+Image"
            }
            alt={p.naziv}
            onError={(e) => {
              e.currentTarget.onerror = null;
              e.currentTarget.src = "https://via.placeholder.com/300x200?text=No+Image";
            }}
          />
          <div className="row">
            <h4>{p.naziv}</h4>
            <span className="price">{p.cena} RSD</span>
          </div>
          <p>{p.opis}</p>
          {addToCart && (
            <button
              onClick={() => {
                addToCart(p);
                alert(`${p.naziv} dodat u korpu!`);
              }}
              className="btn-add"
            >
              Dodaj u korpu
            </button>
          )}
        </div>
      ))}
    </div>
  );
};

export default ProductsPage;
