package com.uptc.parking.exception;

public class ParkingFullException extends RuntimeException {
    public ParkingFullException(String message) {
        super(message);
    }

    public ParkingFullException() {
        super("El parqueadero ha alcanzado su capacidad máxima.");
    }
}
