package fr.epita.proxibanquesi.dto.client;

import java.util.Date;

public record ClientDto(
        Long id,
        String first_name,
        String last_name,
        String address,
        String postcode,
        String city,
        String phone_number,
        Date deleted_at,
        Long id_conseiller
) {}
