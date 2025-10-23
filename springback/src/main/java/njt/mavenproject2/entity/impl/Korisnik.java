package njt.mavenproject2.entity.impl;

import jakarta.persistence.*;
import njt.mavenproject2.entity.MyEntity;

@Entity
@Table(name = "korisnici",
        uniqueConstraints = {
                @UniqueConstraint(name="uk_korisnik_korisnicko_ime", columnNames="korisnicko_ime"),
                @UniqueConstraint(name="uk_korisnik_email", columnNames="email")
        })
public class Korisnik implements MyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=50)
    private String korisnickoIme;

    @Column(nullable=false, length=120)
    private String email;

    @Column(nullable=false)
    private String lozinkaHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private Uloga uloga = Uloga.KORISNIK;

    @Column(nullable=false)
    private boolean aktivan = false;

    public Korisnik() {}
    public Korisnik(Long id){ this.id = id; }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public String getKorisnickoIme(){ return korisnickoIme; }
    public void setKorisnickoIme(String korisnickoIme){ this.korisnickoIme = korisnickoIme; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }

    public String getLozinkaHash(){ return lozinkaHash; }
    public void setLozinkaHash(String lozinkaHash){ this.lozinkaHash = lozinkaHash; }

    public Uloga getUloga(){ return uloga; }
    public void setUloga(Uloga uloga){ this.uloga = uloga; }

    public boolean isAktivan(){ return aktivan; }
    public void setAktivan(boolean aktivan){ this.aktivan = aktivan; }

    @Override
    public String toString() {
        return "Korisnik{" +
                "id=" + id +
                ", korisnickoIme='" + korisnickoIme + '\'' +
                ", email='" + email + '\'' +
                ", uloga=" + uloga +
                ", aktivan=" + aktivan +
                '}';
    }
}
