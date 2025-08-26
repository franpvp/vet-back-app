package com.example.gestion_citas.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDto {

    @NotNull(message = "El id del cliente no puede ser nulo")
    private Long id;
    @NotNull(message = "El rut del cliente no puede ser nulo")
    private String rut;
    @NotNull(message = "El nombre del cliente no puede ser nulo")
    private String nombre;
    @NotNull(message = "El apellido paterno del cliente no puede ser nulo")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "El campo apellidoPaterno solo puede contener letras")
    private String apellidoPaterno;
    @NotNull(message = "El apellido materno del cliente no puede ser nulo")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "El campo apellidoPaterno solo puede contener letras")
    private String apellidoMaterno;
    @NotNull(message = "La edad del cliente no puede ser nulo")
    @Positive(message = "El campo edad debe ser un número positivo")
    private String edad;
    @NotNull(message = "El numero de contacto del cliente no puede ser nulo")
    private String numeroContacto;
    @NotNull(message = "La direccion del cliente no puede ser nulo")
    private String direccion;

}