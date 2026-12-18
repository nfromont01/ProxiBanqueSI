package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;
import fr.epita.proxibanquesi.entity.Conseiller;
import fr.epita.proxibanquesi.mapper.ConseillerMapper;
import fr.epita.proxibanquesi.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConseillerServiceImpl implements ConseillerService
{
    private final ConseillerRepository conseillerRepository;
    private final ConseillerMapper mapper;

    @Override
    public ConseillerDto createConseiller(ConseillerCreateDto dto)
    {
        Conseiller entity = mapper.toEntity(dto);
        Conseiller saved = conseillerRepository.save(entity);
        return mapper.toDto(saved);
    }
}
