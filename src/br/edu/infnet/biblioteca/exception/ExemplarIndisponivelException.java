package br.edu.infnet.biblioteca.exception;

public class ExemplarIndisponivelException extends RuntimeException {
    public ExemplarIndisponivelException(String mensagem) {
        super(mensagem);
    }
}
