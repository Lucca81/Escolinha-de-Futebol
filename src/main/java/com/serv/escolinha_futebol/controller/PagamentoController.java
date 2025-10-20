package com.serv.escolinha_futebol.controller;


import com.serv.escolinha_futebol.request.PagamentoRequestDto;
import com.serv.escolinha_futebol.response.PagamentoResponseDtoCompleto;
import com.serv.escolinha_futebol.service.PagamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pagamento")
public class PagamentoController {

    private final PagamentoService pagamentoService;

    @PostMapping("/{cpf}")
    public ResponseEntity<PagamentoResponseDtoCompleto> registrarPagamento(@PathVariable String cpf, @RequestBody PagamentoRequestDto novoPagamento){
        PagamentoResponseDtoCompleto pagamento = pagamentoService.registrarPagamentoPorCpf(cpf,novoPagamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(pagamento);
    }

    @GetMapping("/status/{cpf}")
    public ResponseEntity<Boolean> varisficarStatusPagamento(@PathVariable String cpf, @RequestParam String mesPagamento ){
        boolean status = pagamentoService.verificarStatusPagamento(cpf, mesPagamento);
        return ResponseEntity.ok(status);


    }

}
