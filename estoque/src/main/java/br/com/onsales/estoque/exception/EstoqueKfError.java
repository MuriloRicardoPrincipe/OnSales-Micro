package br.com.onsales.estoque.exception;

public class EstoqueKfError extends RuntimeException {
    public EstoqueKfError(String message, Exception e) {
        super(message);
    }
}
