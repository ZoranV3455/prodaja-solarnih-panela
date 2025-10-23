import React, { useEffect, useState } from "react";
import http from "../api/http";
import "../css/Proizvodi.css";

const ProizvodiSimple = () => {
  const [data, setData] = useState([]);
  const [q, setQ] = useState("");
  const [sort, setSort] = useState({ by: "id", dir: "asc" });

  const [novoIme, setNovoIme] = useState("");
  const [novaCena, setNovaCena] = useState("");

  const [editingId, setEditingId] = useState(null);

  function toggleSort(col) {
    setSort((s) =>
      s.by === col ? { by: col, dir: s.dir === "asc" ? "desc" : "asc" } : { by: col, dir: "asc" }
    );
  }

  useEffect(() => {
    loadData();
  }, []);

  async function loadData() {
    try {
      const res = await http.get("/proizvod");
      setData(Array.isArray(res.data) ? res.data : []);
    } catch (e) {
      alert("Greska pri ucitavanju podataka: " + (e?.response?.data?.message || e.message));
    }
  }

  const prikazani = data
    .filter(
      (p) =>
        p.naziv.toLowerCase().includes(q.toLowerCase()) ||
        String(p.cena).toLowerCase().includes(q.toLowerCase())
    )
    .sort((a, b) => {
      const va = a[sort.by];
      const vb = b[sort.by];
      if (va == null) return 1;
      if (vb == null) return -1;
      if (typeof va === "number" && typeof vb === "number") {
        return sort.dir === "asc" ? va - vb : vb - va;
      }
      return sort.dir === "asc"
        ? String(va).localeCompare(String(vb))
        : String(vb).localeCompare(String(va));
    });

  async function handleDelete(id) {
    if (!window.confirm("Da li ste sigurni da zelite da obrisete proizvod?")) return;
    try {
      await http.delete(`/proizvod/${id}`);
      setData((prev) => prev.filter((p) => p.id !== id));
    } catch (e) {
      alert(e?.response?.data?.message || e.message);
    }
  }

  async function handleSubmit(e) {
    e.preventDefault();
    if (!novoIme.trim() || !novaCena.trim()) {
      alert("Unesite naziv i cenu proizvoda.");
      return;
    }

    try {
      if (editingId == null) {
        // CREATE
        const res = await http.post("/proizvod", {
          naziv: novoIme.trim(),
          cena: parseFloat(novaCena.trim()),
        });
        setData((prev) => [...prev, res.data]);
      } else {
        // UPDATE
        const res = await http.put(`/proizvod/${editingId}`, {
          id: editingId,
          naziv: novoIme.trim(),
          cena: parseFloat(novaCena.trim()),
        });
        setData((prev) => prev.map((p) => (p.id === editingId ? res.data : p)));
      }

      setNovoIme("");
      setNovaCena("");
      setEditingId(null);
    } catch (e) {
      alert(e?.response?.data?.message || e.message);
    }
  }

  function startEdit(row) {
    setEditingId(row.id);
    setNovoIme(row.naziv ?? "");
    setNovaCena(row.cena ?? "");
  }

  function cancelEdit() {
    setEditingId(null);
    setNovoIme("");
    setNovaCena("");
  }

  return (
    <div className="container admin-wrap">
      <header className="admin-head">
        <div>
          <h1>Proizvodi solarne opreme</h1>
          <p className="muted">Pregled i uređivanje proizvoda u sistemu.</p>
        </div>
        <div className="row-gap">
          <input
            className="input"
            placeholder="Pretraga (naziv, cena...)"
            value={q}
            onChange={(e) => setQ(e.target.value)}
          />
          <button className="btn" onClick={loadData}>
            Osveži
          </button>
        </div>
      </header>

      <form
        className="panel"
        onSubmit={handleSubmit}
        style={{
          marginBottom: 12,
          display: "flex",
          gap: 8,
          alignItems: "center",
          flexWrap: "wrap",
        }}
      >
        <input
          className="input"
          placeholder="Naziv"
          value={novoIme}
          onChange={(e) => setNovoIme(e.target.value)}
        />
        <input
          className="input"
          placeholder="Cena"
          value={novaCena}
          onChange={(e) => setNovaCena(e.target.value)}
          type="number"
          step="0.01"
        />
        <button className="btn primary" type="submit">
          Sačuvaj
        </button>

        {editingId != null && (
          <button className="btn" type="button" onClick={cancelEdit}>
            Otkaži
          </button>
        )}
      </form>

      <table className="table">
        <thead>
          <tr>
            <th onClick={() => toggleSort("id")}>
              ID {sort.by === "id" && (sort.dir === "asc" ? "▲" : "▼")}
            </th>
            <th onClick={() => toggleSort("naziv")}>
              Naziv {sort.by === "naziv" && (sort.dir === "asc" ? "▲" : "▼")}
            </th>
            <th onClick={() => toggleSort("cena")}>
              Cena {sort.by === "cena" && (sort.dir === "asc" ? "▲" : "▼")}
            </th>
            <th>Akcije</th>
          </tr>
        </thead>
        <tbody>
          {prikazani.map((p) => (
            <tr key={p.id}>
              <td>{p.id}</td>
              <td>{p.naziv}</td>
              <td>{p.cena} RSD</td>
              <td>
                <button className="btn" onClick={() => startEdit(p)}>
                  Izmeni
                </button>
                <button className="btn danger" onClick={() => handleDelete(p.id)}>
                  Obriši
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default ProizvodiSimple;
