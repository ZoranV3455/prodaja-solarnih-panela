import React, { useEffect, useState } from "react";
import http from "../api/http";
import "../css/admin-orders.css"; // možeš koristiti isti CSS kao za Admin

const MyOrdersPage = () => {
  const [racuni, setRacuni] = useState([]);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState("");

  // formatiranje datuma
  const fmtDate = (s) => (s ? s.replace("T", " ").slice(0, 19) : "");

  // računanje ukupne cene računa
  const ukupno = (stavke) =>
    (stavke || []).reduce(
      (sum, it) => sum + (it.cenaPoKomadu || 0) * (it.kolicina || 0),
      0
    );

  // naziv proizvoda (ako backend ne vraća ime, prikazujemo privremeno "Proizvod #ID")
  const nazivProizvoda = (stavka) => stavka.naziv || `Proizvod #${stavka.solarniPanelId}`;

  const ucitaj = async () => {
    try {
      setLoading(true);
      // backend vraća račune samo za trenutno ulogovanog korisnika
      const rRes = await http.get("/racun");
      setRacuni(rRes.data || []);
      setErr("");
    } catch (e) {
      console.error(e);
      setErr("Greška pri učitavanju računa.");
    } finally {
      setLoading(false);
    }
  };

  const toggleStavke = (id) => {
    setRacuni(racuni.map((r) => (r.id === id ? { ...r, _open: !r._open } : r)));
  };

  useEffect(() => {
    ucitaj();
  }, []);

  if (loading) return <div className="panel">Učitavanje…</div>;
  if (err) return <div className="panel error">{err}</div>;

  return (
    <div className="admin-wrap">
      <div className="admin-head">
        <h1>Moji računi</h1>
        <button className="btn-outline" onClick={ucitaj}>
          Osveži
        </button>
      </div>

      <div className="table-wrap">
        <table className="table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Datum</th>
              <th>Status</th>
              <th className="right">Stavki</th>
              <th className="right">Ukupno</th>
              <th>Akcije</th>
            </tr>
          </thead>
          <tbody>
            {racuni.map((r) => (
              <React.Fragment key={r.id}>
                <tr>
                  <td data-label="ID">#{r.id}</td>
                  <td data-label="Datum">{fmtDate(r.datumKreiranja)}</td>
                  <td data-label="Status">{r.status}</td>
                  <td data-label="Stavki" className="right">
                    {r.stavke?.length ?? 0}
                  </td>
                  <td data-label="Ukupno" className="right">
                    {ukupno(r.stavke)} RSD
                  </td>
                  <td className="actions">
                    <button className="btn" onClick={() => toggleStavke(r.id)}>
                      {r._open ? "Sakrij" : "Stavke"}
                    </button>
                  </td>
                </tr>

                {r._open && (
                  <tr className="items-row">
                    <td colSpan="6">
                      {r.stavke && r.stavke.length > 0 ? (
                        <ul className="items">
                          {r.stavke.map((it) => (
                            <li key={it.id}>
                              <span>{nazivProizvoda(it)}</span>
                              <span>
                                x{it.kolicina} × {it.cenaPoKomadu} RSD
                              </span>
                            </li>
                          ))}
                        </ul>
                      ) : (
                        <em>Nema stavki.</em>
                      )}
                    </td>
                  </tr>
                )}
              </React.Fragment>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default MyOrdersPage;
