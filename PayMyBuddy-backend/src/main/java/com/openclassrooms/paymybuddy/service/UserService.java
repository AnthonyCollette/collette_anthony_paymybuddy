package com.openclassrooms.paymybuddy.service;

import com.openclassrooms.paymybuddy.dto.UserUpdateDTO;
import com.openclassrooms.paymybuddy.model.User;
import com.openclassrooms.paymybuddy.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void updateUser(String email, UserUpdateDTO userUpdateDTO) {
        User currentUser = userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("No user with this email address was found"));

        currentUser.setUsername(userUpdateDTO.getUsername());

        if (!currentUser.getEmail().equals(userUpdateDTO.getEmail()) && userRepository.existsByEmail(userUpdateDTO.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already used");
        }

        currentUser.setEmail(userUpdateDTO.getEmail());

        if (userUpdateDTO.getPassword() != null && !userUpdateDTO.getPassword().isBlank()) {
            currentUser.setPassword(passwordEncoder.encode(userUpdateDTO.getPassword()));
        }

        userRepository.save(currentUser);
    }

    @Transactional
    public void addBalance(BigDecimal amount, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("No user with this email address was found"));

        user.setBalance(user.getBalance().add(amount));
    }

    @Transactional
    public void reduceBalance(BigDecimal amount, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("No user with this email address was found"));

        user.setBalance(user.getBalance().subtract(amount));
    }

}
