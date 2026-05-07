package com.weatherapi.exception;

public class CidadeNaoEncontradaException extends RuntimeException {
    public CidadeNaoEncontradaException(String cidade) {
        super("Cidade não encontrada: " + cidade);
    }
}
