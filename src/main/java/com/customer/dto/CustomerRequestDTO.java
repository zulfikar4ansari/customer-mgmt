package com.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CustomerRequestDTO(
        @NotBlank(message = "name field should not be empty")
        @Size(min = 4,max = 20)
        String name,

        @NotBlank(message = "email field should not be empty")
        @Email
        String email
) { }

/*Validation is applied on DTOs because they sit at the application boundary,
while Entities belong to the domain and persistence layer.*/

