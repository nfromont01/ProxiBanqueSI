package fr.epita.proxibanquesi.dto.client;

import jakarta.validation.constraints.NotNull;

import java.util.Date;

public record ClientDeleteDto(
        @NotNull
        Long id,
        String first_name,
        String last_name,
        String address,
        String postcode,
        String city,
        String phone_number,
        Date deleted_at
) {}
