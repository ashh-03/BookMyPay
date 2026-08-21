package org.bookmypay.userservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.bookmypay.userservice.dto.AuthResponse;
import org.bookmypay.userservice.dto.LoginRequest;
import org.bookmypay.userservice.dto.RegisterRequest;
import org.bookmypay.userservice.entity.Role;
import org.bookmypay.userservice.entity.RoleType;
import org.bookmypay.userservice.entity.User;
import org.bookmypay.userservice.repository.RoleRepository;
import org.bookmypay.userservice.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;



    //-------------register-------------
    @Transactional
    public AuthResponse register(
            RegisterRequest request
    ) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException(
                    "Email already exists"
            );
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException(
                    "Username already exists"
            );
        }




        Role userRole =
                roleRepository
                        .findByName("ROLE_USER")
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Default role not found"
                                )
                        );

        Role adminRole =
                roleRepository
                        .findByName("ROLE_ADMIN")
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Default role not found"
                                )
                        );


        User user =
                User.builder()
                        .username(request.getUsername())
                        .email(request.getEmail())
                        .password(
                                passwordEncoder.encode(
                                        request.getPassword()
                                )
                        )
                        .fullName(request.getFullName())
                        .phoneNumber(request.getPhoneNumber())
                        .roles(Set.of(userRole , adminRole))
                        .build();

        User savedUser =
                userRepository.save(user);

        String token =
                jwtService.generateToken(savedUser);

        return AuthResponse.builder()
                .token(token)
                .build();
    }

//-----------------------------------------------------------------------------------------
    //-------------login-------------

    public AuthResponse login(
            LoginRequest request
    ) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user =
                userRepository
                        .findByEmail(request.getEmail())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found"
                                )
                        );

        String token =
                jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(token)
                .build();
    }
}
