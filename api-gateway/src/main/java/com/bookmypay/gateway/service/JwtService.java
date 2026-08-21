package com.bookmypay.gateway.service;




import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;


@Service
public class JwtService {


    @Value("${jwt.secret}")
    private String SECRET;



    private SecretKey getSignKey(){

        byte[] keyBytes =
                Decoders.BASE64.decode(SECRET);

        return Keys.hmacShaKeyFor(keyBytes);
    }




    private Claims extractAllClaims(String token){

        return Jwts.parser()

                .verifyWith(getSignKey())

                .build()

                .parseSignedClaims(token)

                .getPayload();

    }

    //----this to extract permission...
//    public List<String> extractPermission(String token) {
//
//        return extractAllClaims(token)
//                .get("permission" , List.class);
//    }





    public String extractUsername(String token){

        return extractAllClaims(token)
                .getSubject();

    }





    public Long extractUserId(String token){

        return extractAllClaims(token)
                .get("userId", Long.class);

    }




    public List<String> extractRoles(String token){

        return extractAllClaims(token)
                .get("roles", List.class);

    }





    public boolean isTokenValid(String token){

        try{

            extractAllClaims(token);

            return !isExpired(token);

        }
        catch(Exception e){

            return false;

        }

    }





    private boolean isExpired(String token){

        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());

    }

}