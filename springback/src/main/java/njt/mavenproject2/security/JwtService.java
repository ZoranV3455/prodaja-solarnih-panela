package njt.mavenproject2.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

/**
 * Servis za generisanje, verifikaciju i dekodiranje JWT tokena.
 */
@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration-ms}")
    private long expirationMs;

    private Key key() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generate(UserDetails user, Map<String,Object> extra){
        Date now = new Date();
        Date exp = new Date(now.getTime() + expirationMs);
        String token = Jwts.builder()
                .setSubject(user.getUsername())
                .addClaims(extra)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key(), SignatureAlgorithm.HS256)
                .compact();

        System.out.println("[JWT GENERATE] User: " + user.getUsername());
        System.out.println("[JWT GENERATE] Token: " + token);
        System.out.println("[JWT GENERATE] Expires at: " + exp);

        return token;
    }

    public String extractUsername(String token){
        try {
            String username = Jwts.parserBuilder()
                    .setSigningKey(key())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
            System.out.println("[JWT EXTRACT USERNAME] Token: " + token);
            System.out.println("[JWT EXTRACT USERNAME] Username: " + username);
            return username;
        } catch (JwtException e) {
            System.out.println("[JWT EXTRACT USERNAME] Invalid token: " + token);
            e.printStackTrace();
            return null;
        }
    }

    public boolean isValid(String token, UserDetails user){
        try {
            final String un = extractUsername(token);
            boolean valid = un != null && un.equals(user.getUsername()) && !isExpired(token);
            System.out.println("[JWT IS VALID] Token valid for user " + user.getUsername() + ": " + valid);
            return valid;
        } catch (JwtException e) {
            System.out.println("[JWT IS VALID] Exception for token: " + token);
            e.printStackTrace();
            return false;
        }
    }

    private boolean isExpired(String token){
        try {
            Date exp = Jwts.parserBuilder()
                    .setSigningKey(key())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getExpiration();
            boolean expired = exp.before(new Date());
            System.out.println("[JWT IS EXPIRED] Token: " + token + ", expired: " + expired);
            return expired;
        } catch (JwtException e) {
            System.out.println("[JWT IS EXPIRED] Invalid token: " + token);
            e.printStackTrace();
            return true;
        }
    }
}
