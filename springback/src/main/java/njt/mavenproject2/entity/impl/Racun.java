package njt.mavenproject2.entity.impl;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import njt.mavenproject2.entity.MyEntity;

@Entity
@Table(name = "racuni")
public class Racun implements MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RacunStatus status = RacunStatus.KREIRAN;

    @Column(name = "datum_vreme", nullable = false)
    private LocalDateTime datumVreme = LocalDateTime.now();

    @Column(nullable = true)
    private String napomena;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "korisnik_id", nullable = false)
    private Korisnik korisnik;

    @OneToMany(mappedBy = "racun", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaRacuna> stavke = new ArrayList<>();

    public Racun() {}
    public Racun(Long id) { this.id = id; }
    public Racun(Long id, String napomena, Korisnik korisnik) {
        this.id = id;
        this.napomena = napomena;
        this.korisnik = korisnik;
    }

    public void addStavka(StavkaRacuna stavka) {
        stavka.setRacun(this);
        this.stavke.add(stavka);
    }

    public void removeStavka(StavkaRacuna stavka) {
        stavka.setRacun(null);
        this.stavke.remove(stavka);
    }

    // Getteri i setteri
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public RacunStatus getStatus() { return status; }
    public void setStatus(RacunStatus status) { this.status = status; }

    public LocalDateTime getDatumVreme() { return datumVreme; }
    public void setDatumVreme(LocalDateTime datumVreme) { this.datumVreme = datumVreme; }

    public String getNapomena() { return napomena; }
    public void setNapomena(String napomena) { this.napomena = napomena; }

    public Korisnik getKorisnik() { return korisnik; }
    public void setKorisnik(Korisnik korisnik) { this.korisnik = korisnik; }

    public List<StavkaRacuna> getStavke() { return stavke; }
    public void setStavke(List<StavkaRacuna> stavke) { this.stavke = stavke; }
}
