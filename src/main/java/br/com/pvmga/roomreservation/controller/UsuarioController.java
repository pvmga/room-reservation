package br.com.pvmga.roomreservation.controller;

import br.com.pvmga.roomreservation.controller.dto.usuario.UsuarioRequest;
import br.com.pvmga.roomreservation.controller.dto.usuario.UsuarioResponse;
import br.com.pvmga.roomreservation.domain.Usuario;
import br.com.pvmga.roomreservation.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listar() {
        List<UsuarioResponse> usuarios = usuarioService.listarUsuarios()
                .stream()
                .map(UsuarioResponse::from)
                .toList();

        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarPorId(
            @PathVariable Long id
    ) {
        Usuario usuario = usuarioService.buscarPorId(id);

        return ResponseEntity.ok(
                UsuarioResponse.from(usuario)
        );
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> cadastrar(
            @RequestBody UsuarioRequest request
    ) {
        Usuario novoUsuario = usuarioService.cadastrarUsuario(
                request.nome(),
                request.email()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UsuarioResponse.from(novoUsuario));
    }
}
