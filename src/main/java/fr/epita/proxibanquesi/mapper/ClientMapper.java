package fr.epita.proxibanquesi.mapper;

import fr.epita.proxibanquesi.dto.client.ClientCreateDto;
import fr.epita.proxibanquesi.dto.client.ClientDeleteDto;
import fr.epita.proxibanquesi.dto.client.ClientDto;
import fr.epita.proxibanquesi.dto.client.ClientUpdateDto;
import fr.epita.proxibanquesi.entity.Client;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClientMapper {
    ClientDto toDto(Client client);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conseiller", ignore = true)
    Client toEntity(ClientCreateDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conseiller", ignore = true)
    void updateEntity(@MappingTarget Client entity, ClientUpdateDto dto);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "deleted_at", source = "deleted_at")
    void deleteEntity(@MappingTarget Client entity, ClientDeleteDto dto);
}
