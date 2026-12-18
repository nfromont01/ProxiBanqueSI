package fr.epita.proxibanquesi.service;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;

public interface ConseillerService
{
    ConseillerDto createConseiller(ConseillerCreateDto dto);
}
