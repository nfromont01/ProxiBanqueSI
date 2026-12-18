package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.client.ClientCreateDto;
import fr.epita.proxibanquesi.dto.client.ClientDto;
import fr.epita.proxibanquesi.dto.client.ClientUpdateDto;
import fr.epita.proxibanquesi.entity.Client;
import fr.epita.proxibanquesi.mapper.ClientMapper;
import fr.epita.proxibanquesi.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public ClientDto create(ClientCreateDto dto) {
        Client entity = mapper.toEntity(dto);
        Client saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public Optional<ClientDto> update(Long id, ClientUpdateDto dto) {
        return repository.findById(id).map(existing ->
                {
                    mapper.updateEntity(existing, dto);
                    return mapper.toDto(existing);
                }
        );
    }

    @Override
    public void delete(Long id) {}
}
