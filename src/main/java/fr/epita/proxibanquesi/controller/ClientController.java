package fr.epita.proxibanquesi.controller;

import fr.epita.proxibanquesi.dto.client.ClientCreateDto;
import fr.epita.proxibanquesi.dto.client.ClientDto;
import fr.epita.proxibanquesi.dto.client.ClientUpdateDto;
import fr.epita.proxibanquesi.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ClientDto create(@RequestBody @Valid ClientCreateDto dto) {
        return service.create(dto);
    }

    @GetMapping
    List<ClientDto> clients() {
        return service.allClients();
    }

    @GetMapping("{id}")
    ResponseEntity<ClientDto> client(@PathVariable Long id) {
        return service.client(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    ResponseEntity<ClientDto> update(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto dto) {
        return service.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
