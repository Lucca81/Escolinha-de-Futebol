package com.serv.escolinha_futebol.response;

import com.serv.escolinha_futebol.enuns.Categoria;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record AlunoResponseDto(
        Long id,
        String nome,
        Categoria categoria,
        LocalDate dataNascimento,
        String nomeResponsavel,
        String cpf,
        String telefone,
        List<PagamentoResponseDtoSimples> pagamentos // lista de pagamentos simplificada
) {
}
