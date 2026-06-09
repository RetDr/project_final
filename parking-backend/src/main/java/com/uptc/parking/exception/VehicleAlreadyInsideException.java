package com.uptc.parking.exception;

public class VehicleAlreadyInsideException extends RuntimeException {
    private final String placa;

    public VehicleAlreadyInsideException(String placa) {
        super("El vehículo con placa " + placa + " ya se encuentra dentro del parqueadero.");
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }
}
