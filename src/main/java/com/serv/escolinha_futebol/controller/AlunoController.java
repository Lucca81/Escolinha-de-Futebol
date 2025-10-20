package com.serv.escolinha_futebol.controller;



import com.serv.escolinha_futebol.request.AlunoRequestDto;
import com.serv.escolinha_futebol.response.AlunoResponseDto;
import com.serv.escolinha_futebol.service.AlunoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;


    @PostMapping
    public ResponseEntity<AlunoResponseDto> cadastrarAluno(@RequestBody AlunoRequestDto alunoRequestDto){
        AlunoResponseDto alunoSalvo = alunoService.cadastrarAluno(alunoRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(alunoSalvo);
    }

    @GetMapping
    public ResponseEntity<List<AlunoResponseDto>> listarTodos(){
        List<AlunoResponseDto> alunos = alunoService.listarTodos();
        return ResponseEntity.ok(alunos);
    }

    @GetMapping("{id}")
    public ResponseEntity<AlunoResponseDto> buscarAlunoPorId(@PathVariable Long id){
        AlunoResponseDto aluno = alunoService.buscarPorId(id);
        return ResponseEntity.ok(aluno);
    }

    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<AlunoResponseDto> buscarPorCpf(@PathVariable String cpf){
        AlunoResponseDto aluno = alunoService.buscarPorCpf(cpf);
        return ResponseEntity.ok(aluno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoResponseDto> atualizarAluno(@PathVariable Long id, @RequestBody AlunoRequestDto dadosParaAluno){
        AlunoResponseDto alunoAtualizado = alunoService.atualizarAluno(id, dadosParaAluno);
        return ResponseEntity.ok(alunoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAluno(@PathVariable Long id){
        alunoService.deletarAluno(id);
        return ResponseEntity.noContent().build();
    }


}
