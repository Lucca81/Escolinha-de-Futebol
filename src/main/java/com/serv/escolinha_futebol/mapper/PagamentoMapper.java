package com.serv.escolinha_futebol.mapper;


import com.serv.escolinha_futebol.entity.Pagamento;
import com.serv.escolinha_futebol.request.PagamentoRequestDto;
import com.serv.escolinha_futebol.response.PagamentoResponseDtoCompleto;
import com.serv.escolinha_futebol.response.PagamentoResponseDtoSimples;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class PagamentoMapper {

    private final AlunoMapper alunoMapper;

    // 1. Usamos @Lazy para quebrar o ciclo de inicialização do Spring
    public PagamentoMapper(@Lazy AlunoMapper alunoMapper) {
        this.alunoMapper = alunoMapper;
    }

    // Usado dentro do AlunoResponseDto
    public PagamentoResponseDtoSimples toResponseDtoSimples(Pagamento pagamento) {
        return PagamentoResponseDtoSimples.builder()
                .id(pagamento.getId())
                .dataPagamento(pagamento.getDataPagamento())
                .mesPagamento(pagamento.getMesPagamento())
                .valor(pagamento.getValor())
                .build();
    }

    // Usado quando retorna pagamento isolado
    public PagamentoResponseDtoCompleto toResponseDtoCompleto(Pagamento pagamento) {
        return PagamentoResponseDtoCompleto.builder()
                .id(pagamento.getId())
                .dataPagamento(pagamento.getDataPagamento())
                .mesPagamento(pagamento.getMesPagamento())
                .valor(pagamento.getValor())
                // 2. Usamos o novo metodo para evitar o ciclo de dados na resposta
                .aluno(alunoMapper.toResponseDtoSemPagamentos(pagamento.getAluno()))
                .build();
    }

    public Pagamento toDomain(PagamentoRequestDto dto) {
        return Pagamento.builder()
                .dataPagamento(dto.dataPagamento())
                .mesPagamento(dto.mesPagamento())
                .valor(dto.valor())
                .build();
    }
}
