package fr.epita.proxibanquesi.dto.conseiller;

import fr.epita.proxibanquesi.dto.client.ClientDto;

import java.util.List;

public record ConseillerDto(
    Long id,
    List<ClientDto> clients
){}