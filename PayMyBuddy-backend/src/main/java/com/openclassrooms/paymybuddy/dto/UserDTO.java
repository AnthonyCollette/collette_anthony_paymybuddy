package com.openclassrooms.paymybuddy.dto;

import com.openclassrooms.paymybuddy.model.User;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Set;

@Data
public class UserDTO {

    public String username;
    public String email;
    public Set<User> connections;
    public BigDecimal balance;

}
