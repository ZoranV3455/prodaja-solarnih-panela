package njt.mavenproject2.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwt;
    private final AppUserDetailsService uds;

    public JwtAuthFilter(JwtService jwt, AppUserDetailsService uds) {
        this.jwt = jwt;
        this.uds = uds;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        System.out.println("JwtAuthFilter: počinje filtriranje za URL: " + req.getRequestURI());

        String auth = req.getHeader("Authorization");
        System.out.println("JwtAuthFilter: Authorization header = " + auth);

        if (auth != null && auth.startsWith("Bearer ")) {
            String token = auth.substring(7);
            String username = null;
            try {
                username = jwt.extractUsername(token);
                System.out.println("JwtAuthFilter: token username = " + username);
            } catch (Exception e) {
                System.out.println("JwtAuthFilter: greška pri ekstrakciji username-a iz tokena: " + e.getMessage());
            }

            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails ud = uds.loadUserByUsername(username);
                System.out.println("JwtAuthFilter: učitan UserDetails = " + ud.getUsername() + ", authorities = " + ud.getAuthorities());

                if (jwt.isValid(token, ud)) {
                    System.out.println("JwtAuthFilter: token je validan, postavljanje autentifikacije");
                    UsernamePasswordAuthenticationToken at =
                            new UsernamePasswordAuthenticationToken(ud, null, ud.getAuthorities());
                    at.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));
                    SecurityContextHolder.getContext().setAuthentication(at);
                } else {
                    System.out.println("JwtAuthFilter: token nije validan");
                }
            } else if (username == null) {
                System.out.println("JwtAuthFilter: username iz tokena je null");
            } else {
                System.out.println("JwtAuthFilter: autentifikacija je već postavljena u SecurityContext-u");
            }
        } else {
            System.out.println("JwtAuthFilter: Authorization header nije prisutan ili ne počinje sa 'Bearer '");
        }

        chain.doFilter(req, res);
        System.out.println("JwtAuthFilter: filtriranje završeno za URL: " + req.getRequestURI());
    }
}
