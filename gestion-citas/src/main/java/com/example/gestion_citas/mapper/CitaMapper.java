package com.example.gestion_citas.mapper;

import com.example.gestion_citas.dto.CitaDto;
import com.example.gestion_citas.persistence.entity.CitaEntity;

public class CitaMapper {

    public static CitaEntity citaDtoToEntity(CitaDto citaDto){
        return CitaEntity.builder()
                .mascotaIds(citaDto.getMascotaIds())
                .fechaCita(citaDto.getFechaCita())
                .horaCita(citaDto.getHoraCita())
                .rutCliente(citaDto.getRutCliente())
                .motivoConsulta(citaDto.getMotivoConsulta())
                .estado(citaDto.getEstado())
                .costoConsulta(citaDto.getCostoConsulta())
                .fechaCreacion(citaDto.getFechaCreacion())
                .build();
    }

    public static CitaDto citaEntityToDto(CitaEntity citaEntity){
        return CitaDto.builder()
                .mascotaIds(citaEntity.getMascotaIds())
                .fechaCita(citaEntity.getFechaCita())
                .horaCita(citaEntity.getHoraCita())
                .rutCliente(citaEntity.getRutCliente())
                .motivoConsulta(citaEntity.getMotivoConsulta())
                .estado(citaEntity.getEstado())
                .costoConsulta(citaEntity.getCostoConsulta())
                .fechaCreacion(citaEntity.getFechaCreacion())
                .build();
    }
}
