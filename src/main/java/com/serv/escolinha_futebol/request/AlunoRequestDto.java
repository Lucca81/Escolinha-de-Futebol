package com.serv.escolinha_futebol.request;

import com.serv.escolinha_futebol.enuns.Categoria;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record AlunoRequestDto(
        String nome,
        Categoria categoria,
        LocalDate dataNascimento,
        String nomeResponsavel,
        String cpf,
        String telefone
) {
}
