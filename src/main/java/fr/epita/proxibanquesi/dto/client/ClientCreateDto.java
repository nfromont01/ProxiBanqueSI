package fr.epita.proxibanquesi.dto.client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClientCreateDto(
        @NotBlank(message = "First name should not be empty")
        String first_name,
        @NotBlank(message = "Last name should not be empty")
        String last_name,
        String address,
        String postcode,
        String city,
        String phone_number,
        @NotNull(message = "Conseiller ID should not be null")
        Long id_conseiller
) {}
