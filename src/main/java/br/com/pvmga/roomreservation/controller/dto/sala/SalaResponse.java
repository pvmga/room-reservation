package br.com.pvmga.roomreservation.controller.dto.sala;

import br.com.pvmga.roomreservation.domain.Sala;

public record SalaResponse(
        Long id,
        String nome,
        Integer capacidade,
        boolean ativa
) {

    public static SalaResponse from(Sala sala) {
        return new SalaResponse(
                sala.getId(),
                sala.getNome(),
                sala.getCapacidade(),
                sala.getAtiva()
        );
    }
}