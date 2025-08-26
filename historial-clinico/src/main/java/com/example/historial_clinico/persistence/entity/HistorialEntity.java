package com.example.historial_clinico.persistence.entity;

import com.example.historial_clinico.dto.MascotaDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HistorialEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "DESC_TRATAMIENTO")
    private String descTratamiento;
    @Column(name = "FECHA_TRATAMIENTO")
    private String fechaTratamiento;
    @Column(name = "MASCOTAS")
    private List<MascotaDto> mascotas;
    @Column(name = "ID_CLIENTE")
    private Long idCliente;

}
