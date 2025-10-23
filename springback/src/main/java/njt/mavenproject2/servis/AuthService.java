package njt.mavenproject2.servis;

import jakarta.transaction.Transactional;
import njt.mavenproject2.dto.impl.*;
import njt.mavenproject2.entity.impl.Uloga;
import njt.mavenproject2.entity.impl.Korisnik;
import njt.mavenproject2.mapper.impl.KorisnikMapper;
import njt.mavenproject2.repository.impl.KorisnikRepository;
import njt.mavenproject2.security.JwtService;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;
import njt.mavenproject2.entity.impl.PasswordResetToken;
import njt.mavenproject2.entity.impl.VerificationToken;
import njt.mavenproject2.repository.impl.PasswordResetTokenRepository;
import njt.mavenproject2.repository.impl.VerificationTokenRepository;
import org.springframework.beans.factory.annotation.Value;

@Service
public class AuthService {

    private final AuthenticationManager authManager;
    private final JwtService jwt;
    private final KorisnikRepository korisnici;
    private final VerificationTokenRepository tokens;
    private final PasswordEncoder encoder;
    private final KorisnikMapper korisnikMapper;
    private final PasswordResetTokenRepository resetTokens;
    private final MailService mail;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    public AuthService(
            AuthenticationManager authManager,
            JwtService jwt,
            KorisnikRepository korisnici,
            VerificationTokenRepository tokens,
            PasswordEncoder encoder,
            KorisnikMapper korisnikMapper,
            PasswordResetTokenRepository resetTokens,
            MailService mail
    ) {
        this.authManager = authManager;
        this.jwt = jwt;
        this.korisnici = korisnici;
        this.tokens = tokens;
        this.encoder = encoder;
        this.korisnikMapper = korisnikMapper;
        this.resetTokens = resetTokens;
        this.mail = mail;
    }

    public KorisnikDto register(RegisterRequest req) throws Exception {
        if (korisnici.existsByKorisnickoIme(req.getUsername()))
            throw new Exception("Korisnicko ime je zauzeto");
        if (korisnici.existsByEmail(req.getEmail()))
            throw new Exception("Email je vec registrovan");

        Korisnik k = new Korisnik();
        k.setKorisnickoIme(req.getUsername());
        k.setEmail(req.getEmail());
        k.setLozinkaHash(encoder.encode(req.getPassword()));
        k.setUloga(Uloga.KORISNIK);

        korisnici.save(k);

        var vt = VerificationToken.of(k, 86400);
        tokens.save(vt);

        String verifyUrl = "http://localhost:8080/api/auth/verify?token=" + vt.getToken();
        String body = """
                Zdravo %s,

                Hvala na registraciji. Molimo potvrdite email klikom na link:

                %s

                Link važi 24h.
                """.formatted(k.getKorisnickoIme(), verifyUrl);

        mail.send(k.getEmail(), "Potvrda naloga", body);

        return korisnikMapper.toDto(k);
    }

    public AuthResponse login(LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));

        String token = jwt.generate((org.springframework.security.core.userdetails.User) auth.getPrincipal(),
                Map.of("role", "KORISNIK"));

        Korisnik me = korisnici.findByKorisnickoIme(req.getUsername());
        return new AuthResponse(token, korisnikMapper.toDto(me));
    }

    @Transactional
    public void requestPasswordReset(String email) {
        Korisnik k = korisnici.findByEmail(email);
        if (k == null) {
            return; // Ne otkrivamo da li email postoji
        }

        PasswordResetToken t = PasswordResetToken.of(k, 1800);
        resetTokens.save(t);

        String link = frontendUrl + "/reset?token=" + t.getToken();
        String html = buildResetEmailHtml(k.getKorisnickoIme(), link);

        mail.sendHtml(k.getEmail(), "Reset lozinke", html);
    }

    private String buildResetEmailHtml(String username, String link) {
        return """
        <div style="font-family: Inter,Segoe UI,Arial,sans-serif; max-width: 560px; margin: 0 auto; padding: 24px; background:#f7f8fb;">
          <div style="background:#fff; border:1px solid #e6e8ef; border-radius:14px; padding:24px;">
            <h2 style="margin:0 0 8px; color:#0f172a;">Pozdrav %s,</h2>
            <p style="margin:0 0 16px; color:#475569;">Dobili smo zahtev za reset lozinke. Klikni na dugme ispod da postaviš novu lozinku.</p>
            <div style="text-align:center; margin:24px 0;">
              <a href="%s" style="display:inline-block; padding:12px 18px; background:#2563eb; color:#fff; text-decoration:none; border-radius:10px; font-weight:700;">
                Postavi novu lozinku
              </a>
            </div>
            <p style="margin:0 0 6px; color:#64748b; font-size:14px;">Ako dugme ne radi, otvori ovaj link u pregledaču:</p>
            <p style="margin:0; word-break:break-all; color:#0f172a; font-size:13px;">%s</p>
            <hr style="border:none; border-top:1px solid #e6e8ef; margin:20px 0;">
            <p style="margin:0; color:#94a3b8; font-size:12px;">Link važi 30 minuta. Ako nisi tražio reset, ignoriši ovaj mejl.</p>
          </div>
        </div>
        """.formatted(username, link, link);
    }

    public void resetPassword(String token, String password) {
        PasswordResetToken t = resetTokens.find(token);
        if (t == null || t.isUsed() || t.isExpired()) {
            throw new RuntimeException("Neispravan ili istekao token.");
        }

        Korisnik k = t.getKorisnik();
        k.setLozinkaHash(encoder.encode(password));
        korisnici.save(k);

        t.setUsed(true);
        resetTokens.save(t);
    }
}
