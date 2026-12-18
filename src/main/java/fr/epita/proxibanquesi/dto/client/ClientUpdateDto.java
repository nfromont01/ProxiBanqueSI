package fr.epita.proxibanquesi.dto.client;

import jakarta.validation.constraints.NotNull;

public record ClientUpdateDto(
        @NotNull(message = "First name should not be blank")
        String first_name,
        @NotNull(message = "Last name should not be blank")
        String last_name,
        String address,
        String postcode,
        String city,
        String phone_number,
        Long id_conseiller
) {}
