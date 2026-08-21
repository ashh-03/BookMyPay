package org.bookmypay.userservice.controller;



import lombok.RequiredArgsConstructor;

import org.bookmypay.commonsecurity.context.UserContext;
import org.bookmypay.commonsecurity.context.UserContextHolder;
import org.bookmypay.userservice.dto.AuthResponse;
import org.bookmypay.userservice.dto.LoginRequest;
import org.bookmypay.userservice.dto.RegisterRequest;
import org.bookmypay.userservice.dto.UserResponse;

import org.bookmypay.userservice.service.AuthService;
import org.bookmypay.userservice.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    private final AuthService authService;

    @PostMapping("/auth/register")
    public AuthResponse register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/auth/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }

    @GetMapping("/profile/{id}")
    public UserResponse getUserById(@PathVariable("id") long id){

       return userService.getUserById(id);
    }




    //----testing-------
    @GetMapping("/username/profile")
    public String profile(
            @RequestHeader("X-Username") String username
    ){

        return "Hello "+username;

    }
//--testing to check whether gateway api sending header or not...
//--here when we hit this mapping after gateway validate it will send claims inside header from token

    @GetMapping("/profile")
    public String profile(
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-Username") String username,
            @RequestHeader("X-Roles") String roles
    ){

        return """
            UserId: %s
            Username: %s
            Roles: %s
            """.formatted(
                userId,
                username,
                roles
        );
    }


    //-----after creating context holder and usercontextFilter
    @GetMapping("/userContext/profile")
    public String profile(){


        UserContext user =
                UserContextHolder.get();


        return """
            UserId: %s
            Username: %s
            Roles: %s
            """
                .formatted(
                        user.getUserId(),
                        user.getUsername(),
                        user.getRoles()
                );

    }

//----testing----

@GetMapping("/me")
public UserContext me(){

    return UserContextHolder.get();

}
}