package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;

import java.util.List;
import java.util.Optional;

public interface ConseillerService
{
    List<ConseillerDto> allConseillers();
    Optional<ConseillerDto> conseiller(Long id);
    ConseillerDto createConseiller(ConseillerCreateDto dto);
    boolean delete(Long id);
}
