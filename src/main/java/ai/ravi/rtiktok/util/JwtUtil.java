package ai.ravi.rtiktok.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Currency;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    private final String publicKeyString;

    private final String privateKeyString;

    private PublicKey publicKey;

    private PrivateKey privateKey;


    public JwtUtil(@Value("${jwt.public-key}") final String publicKey,
                   @Value("${jwt.private-key}") final String privateKey) {

        this.publicKeyString = publicKey;
        this.privateKeyString = privateKey;
    }

    @PostConstruct
    public void init() throws Exception {
        this.publicKey = loadPublicKey();
        this.privateKey = loadPrivateKey();
    }

    private PrivateKey loadPrivateKey() throws Exception {

        byte[] keyBytes = Base64.getDecoder().decode(privateKeyString);
        final PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
        final KeyFactory keyFactory = KeyFactory.getInstance("Ed25519");
        return keyFactory.generatePrivate(keySpec);
    }

    private PublicKey loadPublicKey() throws Exception {

        final byte[] keyBytes = Base64.getDecoder().decode(publicKeyString);
        final X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
        final KeyFactory keyFactory = KeyFactory.getInstance("Ed25519");
        return keyFactory.generatePublic(keySpec);
    }

    public String generateToken(final UserDetails userDetails) {

        final var username = userDetails.getUsername();
        return Jwts.builder()
                .claims(Map.of())
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 30000000))
                .signWith(privateKey)
                .compact();
    }

    private Claims extractAllClaims(final String token) {

        return Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    public <T> T extractClaim(final String token, Function<Claims, T> extractor) {
        final var claims = extractAllClaims(token);
        return extractor.apply(claims);
    }


    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        return extractUsername(token).equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }
}
