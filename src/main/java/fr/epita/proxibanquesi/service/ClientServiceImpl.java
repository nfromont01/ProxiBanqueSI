package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.client.ClientCreateDto;
import fr.epita.proxibanquesi.dto.client.ClientDeleteDto;
import fr.epita.proxibanquesi.dto.client.ClientDto;
import fr.epita.proxibanquesi.dto.client.ClientUpdateDto;
import fr.epita.proxibanquesi.mapper.ClientMapper;
import fr.epita.proxibanquesi.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    @Override
    public List<ClientDto> allClients() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public Optional<ClientDto> client(Long id) {
        return Optional.empty();
    }

    @Override
    public ClientDto create(ClientCreateDto dto) {
        return null;
    }

    @Override
    public Optional<ClientDto> update(Long id, ClientUpdateDto dto) {
        return Optional.empty();
    }

    @Override
    public Optional<ClientDto> delete(Long id, ClientDeleteDto dto) {
        return Optional.empty();
    }

    @Override
    public ClientDto createClient(ClientCreateDto dto) {
        return null;
    }

    @Override
    public Optional<ClientDto> updateClient(ClientUpdateDto dto) {
        return Optional.empty();
    }

    @Override
    public void deleteClient(ClientDeleteDto dto) {

    }
}
