package com.zorvyn.finance.processing.dto;

import com.zorvyn.finance.processing.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AuthResponse(

        String token ,
        @Email
        String email ,
        Role role

) {
}
