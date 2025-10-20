package com.serv.escolinha_futebol.response;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
@Builder
public record PagamentoResponseDtoCompleto(
        Long id,
        LocalDate dataPagamento,
        String mesPagamento,
        BigDecimal valor,
        AlunoResponseDto aluno
) {
}
