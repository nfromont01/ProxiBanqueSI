package fr.epita.proxibanquesi.controller;

import fr.epita.proxibanquesi.dto.client.ClientCreateDto;
import fr.epita.proxibanquesi.dto.client.ClientDeleteDto;
import fr.epita.proxibanquesi.dto.client.ClientDto;
import fr.epita.proxibanquesi.dto.client.ClientUpdateDto;
import fr.epita.proxibanquesi.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService service;

    @PostMapping
    ClientDto create(@RequestBody @Valid ClientCreateDto dto) {
        return service.createClient(dto);
    }

    @GetMapping
    List<ClientDto> clients() {
        return service.allClients();
    }

    @GetMapping("{id}")
    ResponseEntity<ClientDto> coffee(@PathVariable Long id) {
        return service.client(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    public ResponseEntity<ClientDto> put(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto dto) {
        return service.update(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping
    void delete(@RequestBody @Valid ClientDeleteDto dto) { service.deleteClient(dto); }
}
