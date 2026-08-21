package org.bookmypay.userservice.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.bookmypay.userservice.entity.Role;
import org.bookmypay.userservice.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Permission;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class JwtService {


    @Value("${jwt.secret}")
    private String SECRET;

//    private final String SECRET =
//            "VGhpc0lzQVN1cGVyU2VjcmV0S2V5Rm9ySldUQXV0aGVudGljYXRpb24xMjM0NQ==";

    public String generateToken(User userDetail) {

        //------providing multiple claims-----------
        Map<String, Object> claims = new HashMap<>();

        claims.put("email", userDetail.getEmail());

//        //---------------passing jti here also possible....
//        claims.put("jti" , UUID.randomUUID().toString());


        //----putting roles in jwt token----

        claims.put(
                "roles",
                userDetail.getRoles()
                        .stream()
                        .map(Role::getName)
                        .toList()
        );

        claims.put(
                "userId",
                userDetail.getId()
        );

        // we can put permission also in token...


        //--permission..(error because no permission table present and mapped with role)

//        claims.put(
//                "permissions",
//                userDetail.getRoles()
//                        .stream()
//                        .flatMap(role -> role.getPermissions().stream())
//                        .map(Permission::getName)
//                        .distinct()
//                        .toList()
//        );



//------------using builder because I am CREATING a new JWT
        return Jwts.builder()

                //-----this is jti--> jwt id---when user logout,
                // then intead storing whole token we can use this (jti)

                .id(UUID.randomUUID().toString())


                .claims(claims)
                .subject(userDetail.getUsername())

                .issuedAt(new Date())

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60
                        )
                )

                .signWith(
                        getSignKey(),
                        SignatureAlgorithm.HS256
                )

                .compact();
        //---------.compact means convert everything into jwt string---------------
    }


//---------------this is used to prevent termpering-------------

    private SecretKey getSignKey() {

        byte[] keyBytes =
                Decoders.BASE64.decode(SECRET);

        return Keys.hmacShaKeyFor(keyBytes);
    }




//-----------extracting claims from the token---------------
    //---------------using reusable code-------------------

    private Claims extractAllClaims(String token) {


        //----------using parser() because Used when reading an existing token.
        return Jwts.parser()

                //---before reading claims verify Was token signed using my secret key?
                //----if not give exception-------
                .verifyWith(getSignKey())

                .build()

                //---first split token header , payload , signature ---> then decode payload
                //---Recalculates signature using your secret key
                //---compare expected and actual signature
                //---if valid pass otherwise exception....
                .parseSignedClaims(token)

                .getPayload();
    }


    //---------in this we didnt mention any validation for expiration but still internall
    //---------parseSigned will validate expiration and if token is expired it throw...
    //---------io.jsonwebtoken.ExpiredJwtException  exception
    public String extractUsername(String token) {

        return extractAllClaims(token)
                .getSubject();
    }

    //----this to extract permission...
//    public List<String> extractPermission(String token) {
//
//        return extractAllClaims(token)
//                .get("permission" , List.class);
//    }



    public String extractEmail(String token){

        return extractAllClaims(token)
                .get("email" , String.class);
    }


    public Long extractUserId(String token)
    {
        return extractAllClaims(token)
                .get("userId", Long.class);
    }


    public List<String>  extractRoles(String token) {

        return extractAllClaims(token)
                .get("roles", List.class);
    }



    //--------------------------------------------------------
    public boolean isTokenValid(
            String token,
            UserDetails userDetails
    ) {

        String username =
                extractUsername(token);

        return username.equals(
                userDetails.getUsername()
        ) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(
            String token
    ) {

        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }


}