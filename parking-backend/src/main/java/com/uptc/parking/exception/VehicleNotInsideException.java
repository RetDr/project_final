package com.uptc.parking.exception;

public class VehicleNotInsideException extends RuntimeException {
    private final String placa;

    public VehicleNotInsideException(String placa) {
        super("El vehículo con placa " + placa + " no tiene un ingreso activo.");
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }
}
