package njt.mavenproject2.entity.impl;

import java.util.List;
import jakarta.persistence.*;
import njt.mavenproject2.entity.MyEntity;

@Entity
@Table(name = "proizvodjaci")
public class Proizvodjac implements MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String naziv;

    @Column(nullable = false)
    private String adresa;

    @OneToMany(mappedBy = "proizvodjac", cascade = CascadeType.ALL)
    private List<SolarniPanel> solarniPaneli;

    public Proizvodjac() {}

    public Proizvodjac(Long id) {
        this.id = id;
    }

    public Proizvodjac(Long id, String naziv, String adresa, List<SolarniPanel> solarniPaneli) {
        this.id = id;
        this.naziv = naziv;
        this.adresa = adresa;
        this.solarniPaneli = solarniPaneli;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }

    public List<SolarniPanel> getSolarniPaneli() { return solarniPaneli; }
    public void setSolarniPaneli(List<SolarniPanel> solarniPaneli) { this.solarniPaneli = solarniPaneli; }

    @Override
    public String toString() {
        return "Proizvodjac{" +
                "id=" + id +
                ", naziv='" + naziv + '\'' +
                ", adresa='" + adresa + '\'' +
                ", solarniPaneli=" + solarniPaneli +
                '}';
    }
}
