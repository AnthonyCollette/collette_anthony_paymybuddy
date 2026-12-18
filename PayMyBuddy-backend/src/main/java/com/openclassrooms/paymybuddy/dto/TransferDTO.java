package com.openclassrooms.paymybuddy.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferDTO {

    int id;
    @NotNull
    @Positive
    @Digits(integer = 8, fraction = 2)
    BigDecimal amount;
    String description;
    int receiver_id;
    int sender_id;
}
