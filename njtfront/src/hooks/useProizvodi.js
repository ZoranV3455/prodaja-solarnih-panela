import { useEffect, useState } from "react";
import http from "../api/http";

export default function useProizvodi() {
  const [proizvodi, setProizvodi] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  // Učitavanje svih proizvoda sa backenda
  async function fetchAll() {
    setLoading(true);
    try {
      const res = await http.get("/proizvod");
      const data = Array.isArray(res.data) ? res.data : [];
      setProizvodi(
        data
          .filter((x) => x && x.id != null)
          .map((x) => ({
            id: x.id,
            naziv: x.naziv ?? "",
            cena: x.cena ?? 0,
            opis: x.opis ?? "",
          }))
      );
      setError("");
    } catch (e) {
      setError(e?.response?.data?.message || e.message);
    } finally {
      setLoading(false);
    }
  }

  //Poziva se jednom kad se komponenta učita
  useEffect(() => {
    fetchAll();
  }, []);

  //Vraća sve što je potrebno komponentama
  return { proizvodi, loading, error, reload: fetchAll };
}
