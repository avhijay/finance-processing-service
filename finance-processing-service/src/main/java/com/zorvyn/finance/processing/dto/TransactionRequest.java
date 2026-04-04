package com.zorvyn.finance.processing.dto;

import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequest(

        @NotNull

        @Positive
        BigDecimal amount,


        @NotNull
        TransactionType type ,

        @NotNull
        Category category,

        @NotNull

        LocalDate date,


        String notes




) {
}
