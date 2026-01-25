package in.rajendrapatil.foodiesapi.util;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.function.Function;
import javax.crypto.SecretKey;

@Component
public class JwtUtil {

    @Value("${jwt.secret.key}")
    private String SECRET_KEY;

    public String generateToken(UserDetails userDetails) {
        // Implementation for generating JWT token using SECRET_KEY
        Map<String,Object> claims=new HashMap<>();
        return createToken(claims, userDetails.getUsername());
    }

    private String createToken(Map<String,Object> claims, String subject) {
        // Ensure we use a secure key (>= 256 bits) for HS256. If configured secret is too short,
        // derive a 256-bit key by hashing with SHA-256.
        byte[] keyBytes = (SECRET_KEY == null ? new byte[0] : SECRET_KEY.getBytes(StandardCharsets.UTF_8));
        try {
            if (keyBytes.length < 32) { // 32 bytes = 256 bits
                MessageDigest digest = MessageDigest.getInstance("SHA-256");
                keyBytes = digest.digest(keyBytes);
            }
        } catch (Exception e) {
            // If anything goes wrong with hashing, fall back to using the raw UTF-8 bytes
            // (Keys.hmacShaKeyFor will still validate length and may throw a descriptive exception).
        }

        SecretKey key = Keys.hmacShaKeyFor(keyBytes);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours validity
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }


    private Claims extractAllClaims(String token) {
        // Ensure we use the same secure key derivation logic as in createToken
        byte[] keyBytes = (SECRET_KEY == null ? new byte[0] : SECRET_KEY.getBytes(StandardCharsets.UTF_8));
        try {
            if (keyBytes.length < 32) { // 32 bytes = 256 bits
                MessageDigest digest = MessageDigest.getInstance("SHA-256");
                keyBytes = digest.digest(keyBytes);
            }
        } catch (Exception e) {
            // If anything goes wrong with hashing, fall back to using the raw UTF-8 bytes
        }

        SecretKey key = Keys.hmacShaKeyFor(keyBytes);

        return Jwts.parser()
                .setSigningKey(key)
                .parseClaimsJws(token)
                .getBody();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}