package com.serv.escolinha_futebol.service;


import com.serv.escolinha_futebol.entity.Aluno;
import com.serv.escolinha_futebol.entity.Pagamento;
import com.serv.escolinha_futebol.exception.AlunoNaoEncontradoException;
import com.serv.escolinha_futebol.exception.CpfJaCadastradoException;
import com.serv.escolinha_futebol.mapper.AlunoMapper;
import com.serv.escolinha_futebol.repository.AlunoRepository;
import com.serv.escolinha_futebol.repository.PagamentoRepository;
import com.serv.escolinha_futebol.request.AlunoRequestDto;
import com.serv.escolinha_futebol.response.AlunoResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final AlunoMapper alunoMapper;



    @Transactional
    public AlunoResponseDto cadastrarAluno(AlunoRequestDto alunoRequestDto) {
        Aluno aluno = alunoMapper.toDomain(alunoRequestDto);

        if (alunoRepository.existsByCpf(aluno.getCpf())) {
            throw new CpfJaCadastradoException("CPF já cadastrado: " + aluno.getCpf());
        }

        Aluno save = alunoRepository.save(aluno);

        return alunoMapper.toResponseDto(save);
    }

    public List<AlunoResponseDto> listarTodos() {
        List<Aluno> alunos = alunoRepository.findAll();
        return alunos.stream()
                .map(alunoMapper::toResponseDto)
                .toList();
    }

    public AlunoResponseDto buscarPorId(Long id) {
        Optional<Aluno> buscarId = alunoRepository.findById(id);
        return buscarId.map(alunoMapper::toResponseDto).orElseThrow(() -> new AlunoNaoEncontradoException("Aluno não encontrado"));

    }

    public AlunoResponseDto buscarPorCpf(String cpf) {
        Optional<Aluno> porCpf = alunoRepository.findByCpf(cpf);
        return porCpf.map(alunoMapper::toResponseDto).orElseThrow(() -> new AlunoNaoEncontradoException("Aluno não encontrado com o CPF: " + cpf));

    }

    @Transactional
    public AlunoResponseDto atualizarAluno(Long id, AlunoRequestDto dadosParaAtualizar) {
        Aluno alunoExistente = alunoRepository.findById(id).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));


        Optional<Aluno> alunoComMesmoCpf = alunoRepository.findByCpf(dadosParaAtualizar.cpf());
        if (alunoComMesmoCpf.isPresent() && !alunoComMesmoCpf.get().getId().equals(id)) {
            throw new CpfJaCadastradoException("O CPF " + dadosParaAtualizar.cpf() + " já pertence a outro aluno.");
        }

        alunoExistente.setNome(dadosParaAtualizar.nome());
        alunoExistente.setCategoria(dadosParaAtualizar.categoria());
        alunoExistente.setDataNascimento(dadosParaAtualizar.dataNascimento());
        alunoExistente.setNomeResponsavel(dadosParaAtualizar.nomeResponsavel());
        alunoExistente.setCpf(dadosParaAtualizar.cpf());
        alunoExistente.setTelefone(dadosParaAtualizar.telefone());

        Aluno alunoAtualizado = alunoRepository.save(alunoExistente);
        return alunoMapper.toResponseDto(alunoAtualizado);
    }

    @Transactional
    public void deletarAluno(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new AlunoNaoEncontradoException("Aluno não encontrado com o ID: " + id);
        }
        alunoRepository.deleteById(id);
    }


}
