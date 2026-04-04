package com.zorvyn.finance.processing.util;




import com.zorvyn.finance.processing.enums.Role;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(secret.getBytes());
    }


public String generateToken(String email , Role role){


        Date issuedDate = new Date(System.currentTimeMillis());
        Date expiryDate = new Date(System.currentTimeMillis()+expiration);

        return Jwts.builder().setSubject(email).claim("role",role.name())
                .setIssuedAt(issuedDate).setExpiration(expiryDate)
                .signWith(getSigningKey()).compact();





}

public String extractEmail(String token ){
        return Jwts.parserBuilder()
                .setSigningKey (getSigningKey()).build().parseClaimsJws(token)
                .getBody().getSubject();
}


public String extractRole(String token){
        return Jwts.parserBuilder().setSigningKey(getSigningKey())
                .build().parseClaimsJws(token)
                .getBody().get("role",String.class);
}

public boolean validateToken(String token){

        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey()).build()
                    .parseClaimsJws(token);
            return true;
        }catch (Exception e){
            return false;
        }

}


}
