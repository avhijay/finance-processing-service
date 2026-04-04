package com.zorvyn.finance.processing.dto;

import com.zorvyn.finance.processing.enums.Role;
import com.zorvyn.finance.processing.enums.Status;
import jakarta.validation.constraints.Email;

import java.time.LocalDateTime;

public record UserResponse(

        Long id,
        String name,
        @Email
        String email,
        Role role,
        Status status,
        LocalDateTime createdAt

) {
}
