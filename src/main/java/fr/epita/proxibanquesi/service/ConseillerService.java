package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;
import fr.epita.proxibanquesi.entity.Conseiller;

import java.util.List;

public interface ConseillerService
{

    List<ConseillerDto> allConseillers();
    ConseillerDto createConseiller(ConseillerCreateDto dto);

}
