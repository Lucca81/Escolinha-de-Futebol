package com.serv.escolinha_futebol.repository;

import com.serv.escolinha_futebol.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    boolean existsByCpf(String cpf);
    

    Optional<Aluno> findByCpf(String cpf);
}
