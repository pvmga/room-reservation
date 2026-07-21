package br.com.pvmga.roomreservation.controller;

import br.com.pvmga.roomreservation.domain.Sala;
import br.com.pvmga.roomreservation.service.SalaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping
    public ResponseEntity<List<Sala>> listar() {
        return ResponseEntity.ok(
                salaService.listarSalas()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(
            @PathVariable Long id
    ) {
        Sala sala = salaService.buscarPorId(id);

        if (sala == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(sala);
    }

    @PostMapping
    public ResponseEntity<Sala> cadastrar(
            @RequestBody Sala sala
    ) {

        Sala novaSala = salaService.cadastrarSala(sala);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novaSala);
    }
}