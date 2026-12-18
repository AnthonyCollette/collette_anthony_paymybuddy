package com.openclassrooms.paymybuddy.service;

import com.openclassrooms.paymybuddy.dto.TransferRequestDTO;
import com.openclassrooms.paymybuddy.model.Transaction;
import com.openclassrooms.paymybuddy.model.User;
import com.openclassrooms.paymybuddy.repository.TransactionRepository;
import com.openclassrooms.paymybuddy.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TransferService {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public TransferService(UserRepository userRepository, TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public void transfer(String senderEmail, TransferRequestDTO transferRequestDTO) {
        if (senderEmail.equalsIgnoreCase(transferRequestDTO.getReceiverEmail())) {
            throw new IllegalArgumentException("Impossible de se faire un virement à soi-même");
        }

        User sender = userRepository.findByEmail(senderEmail).orElseThrow(() -> new EntityNotFoundException("Emetteur introuvable"));
        User receiver = userRepository.findByEmail(transferRequestDTO.getReceiverEmail()).orElseThrow(() -> new EntityNotFoundException("Destinataire introuvable"));

        if (sender.getBalance().compareTo(transferRequestDTO.getAmount()) < 0) {
            throw new IllegalStateException("Solde insuffisant");
        }

        sender.setBalance(sender.getBalance().subtract(transferRequestDTO.getAmount()));
        receiver.setBalance(receiver.getBalance().add(transferRequestDTO.getAmount()));

        Transaction transaction = new Transaction();
        transaction.setAmount(transferRequestDTO.getAmount());
        transaction.setDescription(transferRequestDTO.getDescription());
        transaction.setReceiver(receiver);
        transaction.setSender(sender);

        transactionRepository.save(transaction);

    }

}
