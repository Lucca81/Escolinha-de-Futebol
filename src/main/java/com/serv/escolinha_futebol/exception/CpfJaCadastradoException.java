package com.serv.escolinha_futebol.exception;

public class CpfJaCadastradoException extends RuntimeException {
    public CpfJaCadastradoException(String mensagem){
        super(mensagem);
    }
}
