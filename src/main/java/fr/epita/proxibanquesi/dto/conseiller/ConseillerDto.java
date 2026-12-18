package fr.epita.proxibanquesi.dto.conseiller;

import fr.epita.proxibanquesi.dto.client.ClientDto;

import java.lang.reflect.Array;

public record ConseillerDto(
    Long id,
    Array<ClientDto>
){}