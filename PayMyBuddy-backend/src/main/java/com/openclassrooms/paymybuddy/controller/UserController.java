package com.openclassrooms.paymybuddy.controller;

import com.openclassrooms.paymybuddy.dto.UserDTO;
import com.openclassrooms.paymybuddy.dto.UserUpdateDTO;
import com.openclassrooms.paymybuddy.mapper.UserMapper;
import com.openclassrooms.paymybuddy.model.User;
import com.openclassrooms.paymybuddy.repository.UserRepository;
import com.openclassrooms.paymybuddy.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserRepository userRepository, UserMapper userMapper) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @PutMapping
    public ResponseEntity<Map<String, String>> updateUser(@Valid @RequestBody UserUpdateDTO userUpdateDTO, Principal principal) {

        userService.updateUser(principal.getName(), userUpdateDTO);
        return ResponseEntity.ok(Map.<String, String>of("message", "Vos informations ont bien été mises à jour."));

    }

    @GetMapping
    public ResponseEntity<UserDTO> getCurrentUser(Principal principal) {
        String email = principal.getName();
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found."));
        return ResponseEntity.ok(userMapper.toUserDTO(user));
    }

}
