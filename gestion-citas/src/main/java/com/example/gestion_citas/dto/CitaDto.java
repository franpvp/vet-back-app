package com.example.gestion_citas.dto;

import com.example.gestion_citas.enums.Estado;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CitaDto {

    private Long id;
    private List<Long> mascotaIds;
    private LocalDate fechaCita;
    private LocalTime horaCita;
    private String rutCliente;
    private String motivoConsulta;
    private Estado estado;
    private Integer costoConsulta;
    private LocalDate fechaCreacion;

}
