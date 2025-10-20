package com.serv.escolinha_futebol.exception;

public class AlunoNaoEncontradoException extends RuntimeException {
    public AlunoNaoEncontradoException(String mensagem){
        super(mensagem);
    }
}
