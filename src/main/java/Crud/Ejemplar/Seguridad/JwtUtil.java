package Crud.Ejemplar.Seguridad;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class JwtUtil {
    
    public static final String SECRET = "8eb95fa23cded60ea039861d4abbb0d9cbe9c0d8c02b7b224162cf728bf6462c4f44b6d0109fdc4ee3775bc3a09e993e397c677091dcd9b50597c3ab885b82a9e9f5eca5ce9055fe87c01ab29dec61c799c46e0b75765f3e688fdf928e736a998bedb36dfb8d3eab55e5737eb76f79de14c399dfaf3ef8439713a7fc171f3633e8087a794f9f8889bc1c8fad8caeffc404348801f0379d1d83218eeb64649e5329efc17c648ce93fdea45b28337f8c92dee007828d523e39415da36017749753df901e4a288ff263b0e3593a729dfb1b83dc32c54aaedd6c2cf7949c2398f05b644d8842a1df8342e1a0a5c706e761a60b8c9e7c3bd282b02135e141d82d1ed4";
    
    public String generateToken(String userName){
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, userName);
    }
    
    private String createToken(Map<String, Object> claims, String userName){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userName)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date (System.currentTimeMillis() + 10000*60*30))
                .signWith(getSignKey(), SignatureAlgorithm.HS256).compact();
    
    }
    
    private Key getSignKey(){
    byte[] keybytes = Decoders.BASE64.decode(SECRET);
    return Keys.hmacShaKeyFor(keybytes); // Asegúrate de que esto devuelve un objeto de tipo Key
}
    
    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject);
    }
    
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    
    private Claims extractAllClaims(String token){
        return Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody();
    }
    
    private Boolean isTokenExpired (String token){
        return extractExpiration(token).before(new Date());
    }
    
    public Date extractExpiration(String token){
        return extractClaim(token,Claims::getExpiration);
    }
    
    public Boolean validateToken(String token, UserDetails userDetails){
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
    
}
