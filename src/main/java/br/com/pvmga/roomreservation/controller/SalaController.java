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
        Sala novaSala = salaService.cadastrarSala(
                request.nome(),
                request.capacidade()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(SalaResponse.from(novaSala));
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<List<SalaResponse>> buscarDisponiveis(
            @RequestParam Integer capacidadeMinima,
            @RequestParam(required = false) Integer capacidadeMaxima
    ) {
        List<Sala> salas;

        if (capacidadeMaxima == null) {
            salas = salaService.buscarSalasDisponiveisPorCapacidade(
                    capacidadeMinima
            );
        } else {
            salas = salaService.buscarSalasDisponiveisPorIntervaloDeCapacidade(
                    capacidadeMinima,
                    capacidadeMaxima
            );
        }

        List<SalaResponse> response = salas.stream()
                .map(SalaResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/busca")
    public ResponseEntity<SalaResponse> buscarPorNome(
            @RequestParam String nome
    ) {
        Sala sala = salaService.buscarPorNome(nome);

        if (sala == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(SalaResponse.from(sala));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalaResponse> alterar(
            @PathVariable Long id,
            @RequestBody SalaRequest request
    ) {
        Sala salaAlterada = salaService.alterarSala(
                id,
                request.nome(),
                request.capacidade()
        );

        return ResponseEntity.ok(
                SalaResponse.from(salaAlterada)
        );
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<SalaResponse> desativar(
            @PathVariable Long id
    ) {
        Sala salaDesativada = salaService.desativarSala(id);

        return ResponseEntity.ok(
                SalaResponse.from(salaDesativada)
        );
    }

    @PatchMapping("/{id}/reativar")
    public ResponseEntity<SalaResponse> reativar(
            @PathVariable Long id
    ) {
        Sala salaReativada = salaService.reativarSala(id);

        return ResponseEntity.ok(
                SalaResponse.from(salaReativada)
        );
    }
}