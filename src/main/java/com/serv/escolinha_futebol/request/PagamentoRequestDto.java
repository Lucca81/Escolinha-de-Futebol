package com.serv.escolinha_futebol.request;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
@Builder
public record PagamentoRequestDto(
        LocalDate dataPagamento,
        String mesPagamento,
        BigDecimal valor
) {
}
