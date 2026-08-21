package org.bookmypay.userservice.service;





import lombok.RequiredArgsConstructor;
import org.bookmypay.userservice.entity.User;
import org.bookmypay.userservice.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(
            String email
    ) throws UsernameNotFoundException {

        User user =
                userRepository.findByEmail(email)

                        .orElseThrow(() ->
                                new UsernameNotFoundException(
                                        "User not found"
                                )
                        );


        //--------this use when we are working with roles only--------------
        List<SimpleGrantedAuthority> authorities =

                user.getRoles()

                        .stream()

                        .map(role ->

                                new SimpleGrantedAuthority(
                                        role.getName()
                                )
                        )

                        .toList();



        //---------------this when we are working with permission

//        List<GrantedAuthority> authorities =
//
//                user.getRoles()
//
//                        .stream()
//
//                        .flatMap(role -> {
//
//                            List<GrantedAuthority> roleAndPermissions =
//
//                                    new ArrayList<>();
//
//                            roleAndPermissions.add(
//
//                                    new SimpleGrantedAuthority(
//                                            role.getName()
//                                    )
//                            );
//
//                            role.getPermissions()
//
//                                    .forEach(permission ->
//
//                                            roleAndPermissions.add(
//
//                                                    new SimpleGrantedAuthority(
//                                                            permission.getName()
//                                                    )
//                                            )
//                                    );
//
//                            return roleAndPermissions.stream();
//                        })
//
//                        .toList();










        return org.springframework.security.core.userdetails.User

                .builder()

                .username(user.getUsername())

                .password(user.getPassword())

                .authorities(authorities)
//                .disabled(!user.isEnabled())

                .build();
    }
}