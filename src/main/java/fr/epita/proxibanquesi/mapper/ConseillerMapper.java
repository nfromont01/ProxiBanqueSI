package fr.epita.proxibanquesi.mapper;


import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;
import fr.epita.proxibanquesi.entity.Conseiller;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = ClientMapper.class, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ConseillerMapper
{
    ConseillerDto toDto(Conseiller conseiller);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "clients", ignore = true)
    Conseiller toEntity(ConseillerCreateDto dto);

}
