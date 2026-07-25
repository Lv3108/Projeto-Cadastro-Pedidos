package exercicio.pedidos.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    public final String SECRET_KEY = "b7d8f92a1c3e456789abcdef123456789abcdef123456789abcdef";
    public Date expiration = new Date(System.currentTimeMillis() + 1000 * 60 * 60);

    public String generateToken(UserDetails user) {
        return Jwts.builder()
                .subject(user.getUsername())
                .expiration(expiration)
                .issuedAt(new Date())
                .signWith(getSigningKey())
                .compact();
    }

    public SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }
    public Claims extractAllClains(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String extractUsername(String token) {
        return extractAllClains(token).getSubject();
    }
    public Date extractExpiration(String token) {
        return extractAllClains(token).getExpiration();
    }
    public Date extractIssueAt(String token) {
        return extractAllClains(token).getIssuedAt();
    }
    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username = extractUsername(token);

        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}
