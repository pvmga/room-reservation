package br.com.pvmga.roomreservation.controller.dto.sala;

public record SalaRequest(
        String nome,
        Integer capacidade
) {
}