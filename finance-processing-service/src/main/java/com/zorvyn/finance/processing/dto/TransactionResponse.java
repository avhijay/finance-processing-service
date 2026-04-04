package com.zorvyn.finance.processing.dto;

import com.zorvyn.finance.processing.enums.Category;
import com.zorvyn.finance.processing.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record TransactionResponse(

        Long id ,
        BigDecimal amount ,
        TransactionType type,
        Category category,
        LocalDate date,
        String notes ,
        String createdBy,
        LocalDateTime createdAt


) {
}
