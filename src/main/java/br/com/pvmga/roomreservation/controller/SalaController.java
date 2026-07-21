package br.com.pvmga.roomreservation.controller;

import br.com.pvmga.roomreservation.controller.dto.sala.SalaRequest;
import br.com.pvmga.roomreservation.controller.dto.sala.SalaResponse;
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
    public ResponseEntity<List<SalaResponse>> listar() {
        List<SalaResponse> salas = salaService.listarSalas()
                .stream()
                .map(SalaResponse::from)
                .toList();

        return ResponseEntity.ok(salas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaResponse> buscarPorId(
            @PathVariable Long id
    ) {
        Sala sala = salaService.buscarPorId(id);

        if (sala == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                SalaResponse.from(sala)
        );
    }

    @PostMapping
    public ResponseEntity<SalaResponse> cadastrar(
            @RequestBody SalaRequest request
    ) {
        Sala sala = new Sala(
                request.nome(),
                request.capacidade()
        );

        Sala novaSala = salaService.cadastrarSala(sala);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SalaResponse.from(novaSala));
    }
}