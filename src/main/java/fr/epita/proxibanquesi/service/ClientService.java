package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.client.ClientCreateDto;
import fr.epita.proxibanquesi.dto.client.ClientDeleteDto;
import fr.epita.proxibanquesi.dto.client.ClientDto;
import fr.epita.proxibanquesi.dto.client.ClientUpdateDto;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

public interface ClientService {
    List<ClientDto> allClients();
    Optional<ClientDto> client(Long id);
    ClientDto create(ClientCreateDto dto);
    Optional<ClientDto> update(Long id, ClientUpdateDto dto);
    Optional<ClientDto> delete(Long id, ClientDeleteDto dto);

    ClientDto createClient(@Valid ClientCreateDto dto);

    Optional<ClientDto> updateClient(@Valid ClientUpdateDto dto);

    void deleteClient(@Valid ClientDeleteDto dto);
}
