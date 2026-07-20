package in.anubhavspring.journalApp.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String SECRET_KEY;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());//define the hash func
    }

    public String extractUsername(String token) {
        Claims claims = extractAllClaims(token);//extracts the payload from the token
        return claims.getSubject();
    }

    public Date extractExpiration(String token) {
        Claims claims = extractAllClaims(token);
        return claims.getExpiration();
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())//initially verify the token with the key
                .build()
                .parseClaimsJws(token)//here we fetch the payload from the verified token
                .getPayload();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());//to check if the date is passed or not
    }

    public Boolean validateToken(String token) {
        return !isTokenExpired(token);
    }


    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<String, Object>();//other extra payload than the username and pass
//        used to create the token
        return createToken(claims,username);
    }
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .claims(claims)//pass in the payload
                .subject(subject)//pass in the user details
                .header().empty().add("typ","JWT")//the kind of header we need and other configs
                .and()
                .issuedAt(new Date(System.currentTimeMillis()))//createdAt used for jwt creation
                .expiration(new Date(System.currentTimeMillis()+1000*60*60))//expiration time
                .signWith(getSigningKey())//digital sign to hash the contents (SHA256)
                .compact();
    }
}
