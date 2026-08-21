package com.bookmypay.gateway.config;




import java.util.List;
import java.util.Map;


public class SecurityRouteConfig {


    public static final Map<String,List<String>> ROLE_RULES =
            Map.of(


                    "/admin",
                    List.of("ROLE_ADMIN"),


                    "/payments",
                    List.of("ROLE_USER", "ROLE_ADMIN"),

                    "/movies",
                    List.of("ROLE_USER", "ROLE_ADMIN")

            );

}