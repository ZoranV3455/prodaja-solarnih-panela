import React, { useEffect, useState } from "react";
import http from "../api/http";
import "../css/admin-orders.css";

const STATUSI = ["KREIRAN", "POTVRDJEN", "OTKAZAN", "ZAVRSEN"];

export default function AdminOrdersPage() {
  const [racuni, setRacuni] = useState([]);
  const [proizvodiById, setProizvodiById] = useState({});
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState("");

  const fmtDate = (s) => (s ? s.replace("T", " ").slice(0, 19) : "");
  const ukupno = (stavke) =>
    (stavke || []).reduce((sum, it) => sum + (it.jedinicnaCena || 0) * (it.kolicina || 0), 0);
  const nazivProizvoda = (pid) => proizvodiById[pid]?.naziv || `Proizvod #${pid}`;

  const ucitaj = async () => {
    try {
      setLoading(true);
      const [rRes, pRes] = await Promise.all([http.get("/racun"), http.get("/proizvod")]);
      setRacuni(rRes.data || []);
      const mapa = {};
      (pRes.data || []).forEach((p) => (mapa[p.id] = p));
      setProizvodiById(mapa);
      setErr("");
    } catch (e) {
      console.error(e);
      setErr("Greska pri ucitavanju racuna.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    ucitaj();
  }, []);

  const obrisiRacun = async (id) => {
    if (!window.confirm(`Obrisati racun #${id}?`)) return;
    try {
      await http.delete(`/racun/${id}`);
      setRacuni(racuni.filter((r) => r.id !== id));
    } catch (e) {
      console.error(e);
      alert("Brisanje nije uspelo.");
    }
  };

  const promeniStatus = async (id, status) => {
    try {
      await http.patch(`/racun/${id}/status?status=${status}`);
      setRacuni(racuni.map((r) => (r.id === id ? { ...r, status } : r)));
    } catch (e) {
      console.error(e);
      alert("Promena statusa nije uspela.");
    }
  };

  const toggleStavke = (id) => {
    setRacuni(racuni.map((r) => (r.id === id ? { ...r, _open: !r._open } : r)));
  };

  if (loading) return <div className="panel">Ucitavanje…</div>;
  if (err) return <div className="panel error">{err}</div>;

  return (
    <div className="admin-wrap">
      <div className="admin-head">
        <h1>Racuni</h1>
        <button className="btn-outline" onClick={ucitaj}>
          Osvezi
        </button>
      </div>

      <div className="table-wrap">
        <table className="table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Korisnik</th>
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
                  <td data-label="Korisnik">{r.korisnikId ?? r.korisnik?.id ?? "-"}</td>
                  <td data-label="Datum">{fmtDate(r.datumKreiranja)}</td>
                  <td data-label="Status">
                    <select
                      value={r.status}
                      onChange={(e) => promeniStatus(r.id, e.target.value)}
                      className="select"
                    >
                      {STATUSI.map((s) => (
                        <option key={s} value={s}>
                          {s}
                        </option>
                      ))}
                    </select>
                  </td>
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
                    <button className="btn danger" onClick={() => obrisiRacun(r.id)}>
                      Obrisi
                    </button>
                  </td>
                </tr>

                {r._open && (
                  <tr className="items-row">
                    <td colSpan="7">
                      {r.stavke && r.stavke.length > 0 ? (
                        <ul className="items">
                          {r.stavke.map((it) => (
                            <li key={it.id}>
                              <span>{nazivProizvoda(it.proizvodId)}</span>
                              <span>
                                x{it.kolicina} × {it.jedinicnaCena} RSD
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
}
