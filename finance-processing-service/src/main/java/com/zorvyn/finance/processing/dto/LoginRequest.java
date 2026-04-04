package com.zorvyn.finance.processing.dto;

import jakarta.validation.constraints.*;

public record LoginRequest(
        @NotNull
        @NotBlank
        @Email
        String email,
        @NotBlank
        @Size(min = 6)
        String password


) {
}
