package security.mael.JwtUtil;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoder;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {
    // ma cle secrete pour fabriquer mon token
    private  static  final  String  SecretKey= "AWED79877NNDIWIAIJII878154894QECSMAEL29BAPJ";
    // j'instanci ici Key et je code en base64


    /*
    ici ce sont les revendications
    ou donnees personnaliser
    a mettre dans le token string
    c'est la cle et object c'est pour accepter tout genre d'object */

    public  String CreateToken(Map<String,Object> claims, String subject){
        return Jwts.builder()
                .claims(claims)//donnees personnalise qu'on ajoute au token
                .subject(subject)
                .expiration(new Date(System.currentTimeMillis()+9000000))
                .issuedAt(new Date(System.currentTimeMillis()))
                .signWith(getSignKey())
                .compact();

    }
    // recupere ma cle secrete et  la decode  et la transforme en String
private SecretKey getSignKey(){
        byte[]  keyBytes = Decoders.BASE64.decode(SecretKey);
        return Keys.hmacShaKeyFor(keyBytes);
}

public String  extractUsername (String token){
        return  extractClaim  (token, Claims::getSubject);
        // extraite l'identifiant   du user
    // je donne le code secret pour verifier
    // je construis le verificateur
    //je parse + verifie la signature
    // si signature ok, je peux lire le contenu
    //recuper l'email

}
public <T> T extractClaim(String token , Function<Claims,T> claimsResolver){
        final  Claims claims= extractAllClaims(token);//cette ligne appel la methodes qui va decoder le token
                return claimsResolver.apply(claims);
}
public Claims extractAllClaims(String token){
        return  Jwts.parser()// initialise le lecteur
                .verifyWith(getSignKey())//verifie le token
                .build()//construit analyseur
                .parseSignedClaims(token) //analyse le token et verifie la
                .getPayload();// recupere le corps du token
}

public  boolean IsTokenValid(String token , UserDetails userDetails){
        final  String username = extractUsername(token);
        return username.equals(userDetails.getUsername())&& !IsTokenExpiration (token);

}
public  boolean IsTokenExpiration(String token){
        return  extractClaim(token, Claims ::getExpiration).before(new Date());
}
}
