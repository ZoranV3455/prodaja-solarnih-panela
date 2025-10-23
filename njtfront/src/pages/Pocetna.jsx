import "../css/Pocetna.css";
import { Footer } from "../components/Footer";

export default function Pocetna() {
  return (
    <>
      {/* HERO */}
      <section className="hero">
        <div className="container hero-grid">
          <div className="hero-copy">
            <span className="pill">Pametna energija za budućnost</span>
            <h1>Solarni sistemi i praćenje potrošnje.</h1>
            <p>
              Prati proizvodnju solarne energije i potrošnju električne energije u realnom vremenu.
              Analiziraj račune, optimizuj troškove i smanji potrošnju pomoću inteligentnog sistema.
            </p>
            <div className="hero-actions">
              <a href="/racuni" className="btn primary">Pregled računa</a>
              <a href="/paneli" className="btn secondary">Solarni paneli</a>
            </div>
          </div>
          <div className="hero-art">
            <img
              src="/slike/paneli.jpg"
              alt="Solar panels"
              className="hero-img"
            />
          </div>
        </div>
      </section>

      {/* FEATURES */}
      <section className="section alt">
        <div className="container">
          <h2>Ključne funkcionalnosti</h2>
          <div className="grid features">
            <div className="feature">
              <h3>💡 Pregled potrošnje</h3>
              <p>Detaljan prikaz svih mesečnih računa i potrošnje energije po objektima.</p>
            </div>
            <div className="feature">
              <h3>🔋 Solarni paneli</h3>
              <p>Praćenje proizvodnje energije i performansi solarnih sistema u realnom vremenu.</p>
            </div>
            <div className="feature">
              <h3>📈 Analitika i izveštaji</h3>
              <p>Statistički prikaz trendova potrošnje i automatsko generisanje mesečnih izveštaja.</p>
            </div>
          </div>
        </div>
      </section>

      {/* CTA */}
      <section className="section cta">
        <div className="container">
          <h2>Uštedi energiju i smanji troškove</h2>
          <p>
            Naša platforma ti omogućava da u realnom vremenu vidiš koliko trošiš i koliko proizvodiš.
            Započni već danas i kontroliši svoje račune.
          </p>
          <a href="/register" className="btn primary">Započni odmah</a>
        </div>
      </section>

  
    </>
  );
}
