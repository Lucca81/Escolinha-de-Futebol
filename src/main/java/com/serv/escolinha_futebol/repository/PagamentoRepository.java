package com.serv.escolinha_futebol.repository;

import com.serv.escolinha_futebol.entity.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
}
