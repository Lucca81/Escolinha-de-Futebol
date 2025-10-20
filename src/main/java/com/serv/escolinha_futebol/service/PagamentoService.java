package com.serv.escolinha_futebol.service;


import com.serv.escolinha_futebol.entity.Aluno;
import com.serv.escolinha_futebol.entity.Pagamento;
import com.serv.escolinha_futebol.exception.AlunoNaoEncontradoException;
import com.serv.escolinha_futebol.mapper.PagamentoMapper;
import com.serv.escolinha_futebol.repository.AlunoRepository;
import com.serv.escolinha_futebol.repository.PagamentoRepository;
import com.serv.escolinha_futebol.request.PagamentoRequestDto;
import com.serv.escolinha_futebol.response.PagamentoResponseDtoCompleto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final AlunoRepository alunoRepository;
    private final PagamentoMapper pagamentoMapper;

    @Transactional
    public PagamentoResponseDtoCompleto registrarPagamentoPorCpf(String cpf, PagamentoRequestDto novoPagamentoDto){
        Aluno aluno = alunoRepository.findByCpf(cpf)
                        .orElseThrow(()-> new AlunoNaoEncontradoException("Não é possivel registrar pagamento: Aluno não encontrado com o CPF " + cpf));


        Pagamento novoPagamento = pagamentoMapper.toDomain(novoPagamentoDto);

        novoPagamento.setAluno(aluno);
        aluno.getPagamentos().add(novoPagamento);


        Pagamento pagamentoSalvo = pagamentoRepository.save(novoPagamento);

        return pagamentoMapper.toResponseDtoCompleto(pagamentoSalvo);
    }
    public boolean verificarStatusPagamento(String cpf, String mesPagamento){
        Aluno aluno = alunoRepository.findByCpf(cpf)
                .orElseThrow(()-> new AlunoNaoEncontradoException("Não é possivel registrar pagamento: Aluno não encontrado com o CPF " + cpf));
        return aluno.getPagamentos() != null &&
                aluno.getPagamentos().stream()
                        .anyMatch(p -> mesPagamento.equalsIgnoreCase(p.getMesPagamento()));
    }
}
