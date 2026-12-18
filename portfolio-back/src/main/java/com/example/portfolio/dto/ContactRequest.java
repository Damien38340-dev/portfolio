package com.example.portfolio.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ContactRequest(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Size(max = 254) @Email String email,
        @Size(max = 100) String company,
        @NotBlank @Size(max = 5000) String content
) {}
