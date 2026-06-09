package com.uptc.parking.exception;

import com.uptc.parking.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private ErrorResponseDTO buildError(int codigo, String error, String detalle, HttpServletRequest request) {
        return ErrorResponseDTO.builder()
                .codigo(codigo)
                .error(error)
                .detalle(detalle)
                .ruta(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
    }

    private ErrorResponseDTO buildError(int codigo, String error, HttpServletRequest request) {
        return buildError(codigo, error, null, request);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildError(404, "Recurso no encontrado", ex.getMessage(), request));
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidCredentials(InvalidCredentialsException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(buildError(401, "Credenciales inválidas", ex.getMessage(), request));
    }

    @ExceptionHandler(AccountDisabledException.class)
    public ResponseEntity<ErrorResponseDTO> handleAccountDisabled(AccountDisabledException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(buildError(403, "Cuenta desactivada", ex.getMessage(), request));
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorResponseDTO> handleDuplicate(DuplicateResourceException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(buildError(409, "Recurso duplicado", ex.getMessage(), request));
    }

    @ExceptionHandler(VehicleAlreadyInsideException.class)
    public ResponseEntity<ErrorResponseDTO> handleVehicleAlreadyInside(VehicleAlreadyInsideException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(buildError(409, "Vehículo ya ingresado", ex.getMessage(), request));
    }

    @ExceptionHandler(VehicleNotInsideException.class)
    public ResponseEntity<ErrorResponseDTO> handleVehicleNotInside(VehicleNotInsideException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError(400, "Vehículo sin ingreso activo", ex.getMessage(), request));
    }

    @ExceptionHandler(ParkingFullException.class)
    public ResponseEntity<ErrorResponseDTO> handleParkingFull(ParkingFullException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(buildError(409, "Parqueadero lleno", ex.getMessage(), request));
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponseDTO> handleBusiness(BusinessException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError(400, "Error de negocio", ex.getMessage(), request));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> erroresCampo = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(e ->
                erroresCampo.put(e.getField(), e.getDefaultMessage()));

        ErrorResponseDTO body = ErrorResponseDTO.builder()
                .codigo(400)
                .error("Error de validación")
                .detalle("Uno o más campos no son válidos.")
                .ruta(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .erroresCampo(erroresCampo)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDTO> handleAccessDenied(AccessDeniedException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(buildError(403, "Acceso denegado", "No tienes permisos para acceder a este recurso.", request));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponseDTO> handleBadCredentials(BadCredentialsException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(buildError(401, "Autenticación fallida", "Usuario o contraseña incorrectos.", request));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGeneral(Exception ex, HttpServletRequest request) {
        log.error("Error no manejado en {}: {}", request.getRequestURI(), ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildError(500, "Error interno del servidor",
                        ex.getMessage() != null ? ex.getMessage() : "Ocurrió un error inesperado.", request));
    }
}
