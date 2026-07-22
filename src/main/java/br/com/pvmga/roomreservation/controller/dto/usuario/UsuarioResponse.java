package br.com.pvmga.roomreservation.controller.dto.usuario;

import br.com.pvmga.roomreservation.domain.Usuario;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        boolean ativo
) {

    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getAtivo()
        );
    }
}
