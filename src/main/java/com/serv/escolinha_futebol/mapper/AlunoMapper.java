package com.serv.escolinha_futebol.mapper;


import com.serv.escolinha_futebol.entity.Aluno;
import com.serv.escolinha_futebol.request.AlunoRequestDto;
import com.serv.escolinha_futebol.response.AlunoResponseDto;
import org.springframework.stereotype.Component;

import java.util.Collections;

import static org.apache.coyote.http11.Constants.a;

@Component
public class AlunoMapper {

    private final PagamentoMapper pagamentoMapper;

    // A injeção do PagamentoMapper continua aqui. O @Lazy será colocado do outro lado.
    public AlunoMapper(PagamentoMapper pagamentoMapper) {
        this.pagamentoMapper = pagamentoMapper;
    }

    public AlunoResponseDto toResponseDto(Aluno aluno) {
        return AlunoResponseDto.builder()
                .id(aluno.getId())
                .nome(aluno.getNome())
                .categoria(aluno.getCategoria())
                .dataNascimento(aluno.getDataNascimento())
                .nomeResponsavel(aluno.getNomeResponsavel())
                .cpf(aluno.getCpf())
                .telefone(aluno.getTelefone())
                .pagamentos(aluno.getPagamentos() == null ? Collections.emptyList() :
                        aluno.getPagamentos().stream()
                                .map(pagamentoMapper::toResponseDtoSimples)
                                .toList())
                .build();
    }


    public AlunoResponseDto toResponseDtoSemPagamentos(Aluno aluno) {
        return AlunoResponseDto.builder()
                .id(aluno.getId())
                .nome(aluno.getNome())
                .categoria(aluno.getCategoria())
                .dataNascimento(aluno.getDataNascimento())
                .nomeResponsavel(aluno.getNomeResponsavel())
                .cpf(aluno.getCpf())
                .telefone(aluno.getTelefone())
                .pagamentos(Collections.emptyList())
                .build();
    }


    public Aluno toDomain(AlunoRequestDto dto) {
        return Aluno.builder()
                .nome(dto.nome())
                .categoria(dto.categoria())
                .dataNascimento(dto.dataNascimento())
                .nomeResponsavel(dto.nomeResponsavel())
                .cpf(dto.cpf())
                .telefone(dto.telefone())
                .build();
    }
}
