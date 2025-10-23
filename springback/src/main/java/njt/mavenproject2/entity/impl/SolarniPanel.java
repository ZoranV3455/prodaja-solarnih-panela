package njt.mavenproject2.entity.impl;

import jakarta.persistence.*;
import njt.mavenproject2.entity.MyEntity;

@Entity
@Table(name="solarni_paneli")
public class SolarniPanel implements MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String naziv;

    @Column(length = 500)
    private String opis;

    @Column(nullable = false)
    private Double cena;

    @Column(name = "slika_url")
    private String slikaUrl;

    @ManyToOne
    @JoinColumn(name = "proizvodjac_id")
    private Proizvodjac proizvodjac;

    public SolarniPanel() {}

    public SolarniPanel(Long id) {
        this.id = id;
    }

    public SolarniPanel(Long id, String naziv, String opis, Double cena, String slikaUrl, Proizvodjac proizvodjac) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.cena = cena;
        this.slikaUrl = slikaUrl;
        this.proizvodjac = proizvodjac;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public Double getCena() { return cena; }
    public void setCena(Double cena) { this.cena = cena; }

    public String getSlikaUrl() { return slikaUrl; }
    public void setSlikaUrl(String slikaUrl) { this.slikaUrl = slikaUrl; }

    public Proizvodjac getProizvodjac() { return proizvodjac; }
    public void setProizvodjac(Proizvodjac proizvodjac) { this.proizvodjac = proizvodjac; }
}
