package com.openclassrooms.paymybuddy.controller;

import com.openclassrooms.paymybuddy.dto.TransferDTO;
import com.openclassrooms.paymybuddy.dto.TransferRequestDTO;
import com.openclassrooms.paymybuddy.service.TransferService;
import com.openclassrooms.paymybuddy.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/balance")
public class BalanceController {

    private final UserService userService;
    private final TransferService transferService;

    public BalanceController(UserService userService, TransferService transferService) {
        this.userService = userService;
        this.transferService = transferService;
    }

    @PostMapping("/deposit")
    public ResponseEntity<Map<String, String>> deposit(@Valid @RequestBody TransferDTO request, Principal principal) {
        userService.addBalance(request.getAmount(), principal.getName());
        return ResponseEntity.ok(Map.of("message", "Votre solde a bien été modifié."));
    }

    @PostMapping("/transfer")
    public ResponseEntity<Map<String, String>> transfer(@Valid @RequestBody TransferRequestDTO transferRequestDTO, Principal principal) {
        transferService.transfer(principal.getName(), transferRequestDTO);
        return ResponseEntity.ok(Map.of("message", "L'argent a bien été envoyé."));
    }

}
