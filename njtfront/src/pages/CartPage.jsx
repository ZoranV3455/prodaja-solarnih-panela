import React from "react";
import http from "../api/http";
import "../css/shop.css";

const CartPage = ({ cart, setCart, korisnikId }) => {

  const updateQuantity = (id, newQty) => {
    if (newQty < 1) return;
    setCart(cart.map((c) => (c.id === id ? { ...c, kolicina: newQty } : c)));
  };

  const removeItem = (id) => {
    setCart(cart.filter((c) => c.id !== id));
  };

  const testToken = async () => {
    const token = localStorage.getItem("token");
    if (!token) {
      alert("Nema tokena! Prijavi se ponovo.");
      return;
    }
    try {
      const res = await http.get("/me");
      console.log("Backend prihvata token:", res.data);
      alert("Token je validan!");
    } catch (err) {
      console.error("Token ne prolazi:", err);
      alert("Token nije validan ili je istekao");
    }
  };

  const kreirajRacun = async () => {
    if (cart.length === 0) {
      alert("Korpa je prazna");
      return;
    }

    // DTO za backend
    const dto = {
      korisnikId,
      napomena: "Kreirano iz React aplikacije",
      stavke: cart.map((c) => ({
        solarniPanelId: c.id, // važno: backend očekuje solarniPanelId
        kolicina: c.kolicina || 1,
        cenaPoKomadu: c.cena
      }))
    };

    console.log("DTO koji šaljem:", dto);

    try {
      const response = await http.post("/racun", dto);
      console.log("Odgovor sa servera:", response.data);
      alert("Racun uspesno kreiran");
      setCart([]);
    } catch (err) {
      if (err.response) {
        console.error("Status:", err.response.status);
        console.error("Data:", err.response.data);
        alert(
          "Greska: " +
            err.response.status +
            " - " +
            JSON.stringify(err.response.data)
        );
      } else {
        console.error(err);
        alert("Doslo je do greske prilikom kreiranja racuna");
      }
    }
  };

  return (
    <div className="cart-wrap">
      <h2>Moja korpa</h2>
      <button onClick={testToken} style={{ marginBottom: "20px" }}>
        Test token
      </button>

      {cart.length === 0 ? (
        <p>Korpa je prazna</p>
      ) : (
        <ul>
          {cart.map((c) => (
            <li key={c.id}>
              <span>
                {c.naziv} {c.cena} RSD
              </span>
              <div className="qty-controls">
                <button
                  onClick={() =>
                    updateQuantity(c.id, (c.kolicina || 1) - 1)
                  }
                >
                  -
                </button>
                <input
                  type="number"
                  min="1"
                  value={c.kolicina || 1}
                  onChange={(e) =>
                    updateQuantity(c.id, parseInt(e.target.value))
                  }
                />
                <button
                  onClick={() =>
                    updateQuantity(c.id, (c.kolicina || 1) + 1)
                  }
                >
                  +
                </button>
              </div>
              <button onClick={() => removeItem(c.id)} className="btn-delete">
                Ukloni
              </button>
            </li>
          ))}
        </ul>
      )}

      {cart.length > 0 && (
        <button onClick={kreirajRacun} className="btn-order">
          Kreiraj racun
        </button>
      )}
    </div>
  );
};

export default CartPage;
