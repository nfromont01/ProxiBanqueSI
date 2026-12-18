package fr.epita.proxibanquesi.dto.client;

import jakarta.validation.constraints.NotBlank;

import java.util.Date;

public record ClientCreateDto(
        @NotBlank(message = "First name should not be empty")
        String first_name,
        @NotBlank(message = "Last name should not be empty")
        String last_name,
        String address,
        String postcode,
        String city,
        String phone_number,
        Date deleted_at,
        Long id_conseiller
) {}
