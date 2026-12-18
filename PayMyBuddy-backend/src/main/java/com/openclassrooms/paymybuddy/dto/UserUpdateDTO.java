package com.openclassrooms.paymybuddy.dto;

import lombok.Data;

@Data
public class UserUpdateDTO {

    private String email;
    private String username;
    private String password;

}

