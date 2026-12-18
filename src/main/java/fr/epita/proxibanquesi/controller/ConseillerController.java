package fr.epita.proxibanquesi.controller;

import fr.epita.proxibanquesi.dto.conseiller.ConseillerCreateDto;
import fr.epita.proxibanquesi.dto.conseiller.ConseillerDto;
import fr.epita.proxibanquesi.service.ConseillerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping
    List<ConseillerDto> coffees()
    {
        return service.allConseillers();
    }
}
