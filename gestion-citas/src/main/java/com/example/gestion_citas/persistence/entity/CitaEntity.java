package com.example.gestion_citas.persistence.entity;

import com.example.gestion_citas.enums.Estado;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "CITAS")
public class CitaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "MASCOTA_ID", nullable = false)
    private List<Long> mascotaIds;
    @Column(name = "FECHA_CITA", nullable = false)
    private LocalDate fechaCita;
    @Column(name = "HORA_CITA", nullable = false)
    private LocalTime horaCita;
    @Column(name = "RUT_CLIENTE", nullable = false)
    private String rutCliente;
    @Column(name = "MOTIVO_CONSULTA", nullable = false)
    private String motivoConsulta;
    @Column(name = "ESTADO", nullable = false)
    private Estado estado;
    @Column(name = "COSTO_CONSULTA", nullable = false)
    private Integer costoConsulta;
    @Column(name = "FECHA_CREACION", nullable = false)
    private LocalDate fechaCreacion;
}
