package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.client.ClientCreateDto;
import fr.epita.proxibanquesi.dto.client.ClientDto;
import fr.epita.proxibanquesi.dto.client.ClientUpdateDto;
import fr.epita.proxibanquesi.entity.Client;
import fr.epita.proxibanquesi.entity.Conseiller;
import fr.epita.proxibanquesi.mapper.ClientMapper;
import fr.epita.proxibanquesi.repository.ClientRepository;
import fr.epita.proxibanquesi.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final ConseillerRepository conseillerRepository;
    private final ClientMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<ClientDto> allClients() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientDto> client(Long id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    @Transactional
    public ClientDto create(ClientCreateDto dto) {
        Conseiller conseiller = conseillerRepository.findById(dto.id_conseiller())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Conseiller not found with id: " + dto.id_conseiller()
                ));

        if (conseiller.getClients().size() >= 10)
        {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Un conseiller ne dois avoir que 10 clients max"
            );
        }

        Client entity = mapper.toEntity(dto);
        conseiller.addClient(entity);
        Client saved = repository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional
    public Optional<ClientDto> update(Long id, ClientUpdateDto dto) {
        return repository.findById(id).map(existing -> {
            if (dto.id_conseiller() != null && !dto.id_conseiller().equals(existing.getConseiller().getId())) {
                Conseiller newConseiller = conseillerRepository.findById(dto.id_conseiller())
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Conseiller not found with id: " + dto.id_conseiller()
                        ));
                if (newConseiller.getClients().size() >= 10) {
                    throw new ResponseStatusException(
                            HttpStatus.UNAUTHORIZED,
                            "Un conseiller ne doit avoir que 10 clients max"
                    );
                }
                existing.getConseiller().removeClient(existing);
                newConseiller.addClient(existing);
            }
            mapper.updateEntity(existing, dto);
            return mapper.toDto(repository.save(existing));
        });
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        return repository.findById(id).map(existing -> {
            existing.setDeleted_at(new Date());
            repository.save(existing);
            return true;
        }).orElse(false);
    }
}
