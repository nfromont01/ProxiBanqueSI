package fr.epita.proxibanquesi.controller;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;
import fr.epita.proxibanquesi.service.ConseillerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("conseiller")
@RequiredArgsConstructor
public class ConseillerController
{

    private final ConseillerService service;

    @PostMapping
    ConseillerDto createCoffee(@RequestBody @Valid ConseillerCreateDto dto)
    {
        return service.createConseiller(dto);
    }
}
