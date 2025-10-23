package njt.mavenproject2.entity.impl;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "verification_tokens")
public class VerificationToken {

    @Id
    private String token; //cuvamo UUID kao string primarni ključ

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "korisnik_id", nullable = false, unique = true)
    private Korisnik korisnik;

    @Column(nullable = false)
    private Instant expiresAt;

    public static VerificationToken of(Korisnik k, long ttlSeconds) {
        VerificationToken t = new VerificationToken();
        t.token = UUID.randomUUID().toString();
        t.korisnik = k;
        t.expiresAt = Instant.now().plusSeconds(ttlSeconds);
        return t;
    }

    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

    // Getteri i setteri
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Korisnik getKorisnik() { return korisnik; }
    public void setKorisnik(Korisnik korisnik) { this.korisnik = korisnik; }

    public Instant getExpiresAt() { return expiresAt; }
    public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }
}
