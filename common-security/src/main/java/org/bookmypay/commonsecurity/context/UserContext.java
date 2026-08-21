package org.bookmypay.commonsecurity.context;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserContext {


    private Long userId;

    private String username;

    private List<String> roles;

}