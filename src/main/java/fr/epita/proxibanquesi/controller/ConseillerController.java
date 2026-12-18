package fr.epita.proxibanquesi.controller;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;
import fr.epita.proxibanquesi.service.ConseillerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("conseiller")
@RequiredArgsConstructor
public class ConseillerController
{

    private final ConseillerService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ConseillerDto createConseiller(@RequestBody(required = false) @Valid ConseillerCreateDto dto)
    {
        return service.createConseiller(dto != null ? dto : new ConseillerCreateDto());
    }

    @GetMapping
    List<ConseillerDto> conseillers()
    {
        return service.allConseillers();
    }

    @GetMapping("{id}")
    ResponseEntity<ConseillerDto> conseiller(@PathVariable Long id)
    {
        return service.conseiller(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> delete(@PathVariable Long id)
    {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
