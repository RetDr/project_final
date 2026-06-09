package com.uptc.parking.exception;

public class DuplicateResourceException extends RuntimeException {
    private final String recurso;
    private final String valor;

    public DuplicateResourceException(String recurso, String valor) {
        super("El " + recurso + " '" + valor + "' ya está registrado.");
        this.recurso = recurso;
        this.valor = valor;
    }

    public String getRecurso() {
        return recurso;
    }

    public String getValor() {
        return valor;
    }
}
