package njt.mavenproject2.security;

import java.util.List;

import njt.mavenproject2.entity.impl.Korisnik;
import njt.mavenproject2.repository.impl.KorisnikRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servis koji Spring Security koristi za učitavanje korisnika
 * prilikom autentifikacije.
 */
@Service
public class AppUserDetailsService implements UserDetailsService {

    // Repository koji služi za dohvat korisnika iz baze
    private final KorisnikRepository korisnici;

    public AppUserDetailsService(KorisnikRepository korisnici) {
        this.korisnici = korisnici;
    }

    /**
     * Učitava korisnika po korisničkom imenu.
     * 
     * @param korisnickoIme korisničko ime korisnika
     * @return UserDetails objekat koji Spring Security koristi za autentifikaciju
     * @throws UsernameNotFoundException ako korisnik ne postoji
     */
    @Override
    public UserDetails loadUserByUsername(String korisnickoIme) throws UsernameNotFoundException {
        // Dohvata korisnika iz baze
        Korisnik k = korisnici.findByKorisnickoIme(korisnickoIme);
        if (k == null) 
            throw new UsernameNotFoundException("Korisnik nije pronađen");

        // Kreiranje authority stringa i print za debug
        String roleWithPrefix = "ROLE_" + k.getUloga().name();
        System.out.println("[AppUserDetailsService] Username: " + k.getKorisnickoIme() +
                           ", Authority: " + roleWithPrefix +
                           ", Aktivan: " + k.isAktivan());

        // Kreira Spring Security User objekat
        return new org.springframework.security.core.userdetails.User(
                k.getKorisnickoIme(),              // username
                k.getLozinkaHash(),                // password hash
                k.isAktivan(),                     // enabled
                true,                              // accountNonExpired
                true,                              // credentialsNonExpired
                true,                              // accountNonLocked
                List.of(new SimpleGrantedAuthority(roleWithPrefix)) // authorities
        );
    }
}
