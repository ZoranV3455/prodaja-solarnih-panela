package njt.mavenproject2.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;

import njt.mavenproject2.dto.impl.*;
import njt.mavenproject2.entity.impl.Korisnik;
import njt.mavenproject2.entity.impl.VerificationToken;
import njt.mavenproject2.repository.impl.KorisnikRepository;
import njt.mavenproject2.repository.impl.VerificationTokenRepository;
import njt.mavenproject2.servis.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth")
public class AuthController {

    private final AuthService authService;
    private final VerificationTokenRepository tokens;
    private final KorisnikRepository korisnici;

    public AuthController(AuthService authService, VerificationTokenRepository tokens, KorisnikRepository korisnici) {
        this.authService = authService;
        this.tokens = tokens;
        this.korisnici = korisnici;
    }

    @PostMapping("/register")
    public ResponseEntity<KorisnikDto> register(@Valid @RequestBody RegisterRequest req) throws Exception {
        return ResponseEntity.ok(authService.register(req));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        // JWT je stateless -> "logout" se obavlja na klijentu (brisanje tokena)
        return ResponseEntity.ok().build();
    }

    @GetMapping("/me")
    public ResponseEntity<KorisnikDto> me(Authentication auth) throws Exception {
        // auth.getName() je korisnickoIme iz SecurityContext-a
        Korisnik k = korisnici.findByKorisnickoIme(auth.getName());
        KorisnikDto dto = new KorisnikDto(k.getId(), k.getKorisnickoIme(), k.getEmail(), k.getUloga());
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/verify")
    public ResponseEntity<?> verify(@RequestParam String token) {
        VerificationToken vt = tokens.find(token);
        if (vt == null) return ResponseEntity.badRequest().body("Neispravan token.");
        if (vt.isExpired()) {
            tokens.delete(vt);
            return ResponseEntity.badRequest().body("Token je istekao.");
        }
        Korisnik k = vt.getKorisnik();
        k.setAktivan(true);
        korisnici.save(k);
        tokens.delete(vt);

        return ResponseEntity.ok("Nalog aktiviran. Sada se možete prijaviti.");
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Void> forgotPassword(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        authService.requestPasswordReset(email);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> body) {
        String token = body.get("token");
        String password = body.get("password");
        if (password == null || password.length() < 6) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Lozinka mora imati bar 6 karaktera.");
        }
        authService.resetPassword(token, password);
        return ResponseEntity.ok("Lozinka je promenjena. Sada se možete prijaviti.");
    }
}
