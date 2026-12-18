package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;
import fr.epita.proxibanquesi.entity.Conseiller;
import fr.epita.proxibanquesi.mapper.ConseillerMapper;
import fr.epita.proxibanquesi.repository.ClientRepository;
import fr.epita.proxibanquesi.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ConseillerServiceImpl implements ConseillerService
{
    private final ConseillerRepository conseillerRepository;
    private final ClientRepository clientRepository;
    private final ConseillerMapper mapper;

    @Override
    @Transactional
    public ConseillerDto createConseiller(ConseillerCreateDto dto)
    {
        Conseiller entity = mapper.toEntity(dto);
        Conseiller saved = conseillerRepository.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConseillerDto> allConseillers()
    {
        return conseillerRepository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ConseillerDto> conseiller(Long id)
    {
        return conseillerRepository.findById(id).map(mapper::toDto);
    }

    @Override
    @Transactional
    public boolean delete(Long id)
    {
        return conseillerRepository.findById(id).map(existing -> {
            if (clientRepository.countAllIncludingDeletedByConseillerId(id) > 0) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Cannot delete conseiller who still has assigned or archived clients"
                );
            }
            conseillerRepository.delete(existing);
            return true;
        }).orElse(false);
    }

}
