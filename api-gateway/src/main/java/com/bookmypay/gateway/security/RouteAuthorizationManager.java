package com.bookmypay.gateway.security;



import org.springframework.stereotype.Component;

import java.util.List;


//---------this is used for hardcoded access control.....
//---------best approach config based

@Component
public class RouteAuthorizationManager {

//------we don't need right now we already declared
    public boolean isPublicRoute(String path){

        return path.startsWith("/users/auth/");

    }



    public boolean requiresAdmin(String path){

        return path.startsWith("/admin/");

    }



    public boolean requiresUser(String path){

        return path.startsWith("/user/")
                ||
                path.startsWith("/payment/");

    }


}