package com.uptc.parking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UsuarioRequestDTO {

    @Size(max = 30, message = "El código institucional no puede exceder 30 caracteres.")
    private String codigoInstitucional;

    @NotBlank(message = "El nombre completo es obligatorio.")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres.")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$", message = "El nombre solo puede contener letras y espacios.")
    private String nombreCompleto;

    @NotBlank(message = "El documento es obligatorio.")
    @Size(min = 5, max = 20, message = "El documento debe tener entre 5 y 20 caracteres.")
    @Pattern(regexp = "^[0-9]+$", message = "El documento solo puede contener números.")
    private String documento;

    @NotBlank(message = "El correo institucional es obligatorio.")
    @Email(message = "El formato del correo no es válido.")
    @Size(max = 100, message = "El correo no puede exceder 100 caracteres.")
    private String correoInstitucional;

    @Pattern(regexp = "^[0-9]{7,15}$", message = "El teléfono debe contener entre 7 y 15 dígitos.")
    private String telefono;
}
