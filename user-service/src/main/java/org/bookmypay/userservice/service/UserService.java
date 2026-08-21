package org.bookmypay.userservice.service;

import lombok.RequiredArgsConstructor;
import org.bookmypay.userservice.dto.UserResponse;
import org.bookmypay.userservice.entity.User;
import org.bookmypay.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public UserResponse getUserById(Long id){

        User user = userRepository.findById(id).orElseThrow(() ->

                new RuntimeException(
                        "User not found"
                ));

        return toResponse(user);


    }





    //-------------helper method---------------

    public UserResponse toResponse(User user){

        return UserResponse.builder()
                .fullName(user.getFullName())
                .username(user.getUsername())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .build();

    }


}
