package njt.mavenproject2.entity.impl;

import jakarta.persistence.*;
import njt.mavenproject2.entity.MyEntity;

@Entity
@Table(name = "stavke_racuna")
public class StavkaRacuna implements MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "racun_id", nullable = false)
    private Racun racun;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "solarni_panel_id", nullable = false)
    private SolarniPanel solarniPanel;

    @Column(nullable = false)
    private int kolicina;

    @Column(nullable = false)
    private double cenaPoKomadu;

    public StavkaRacuna() {}
    public StavkaRacuna(Long id) { this.id = id; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Racun getRacun() { return racun; }
    public void setRacun(Racun racun) { this.racun = racun; }

    public SolarniPanel getSolarniPanel() { return solarniPanel; }
    public void setSolarniPanel(SolarniPanel solarniPanel) { this.solarniPanel = solarniPanel; }

    public int getKolicina() { return kolicina; }
    public void setKolicina(int kolicina) { this.kolicina = kolicina; }

    public double getCenaPoKomadu() { return cenaPoKomadu; }
    public void setCenaPoKomadu(double cenaPoKomadu) { this.cenaPoKomadu = cenaPoKomadu; }

    @Transient
    public double getUkupnaCena() {
        return kolicina * cenaPoKomadu;
    }
}
