package com.example.gestion_citas.mapper;

import com.example.gestion_citas.dto.CitaDto;
import com.example.gestion_citas.persistence.entity.CitaEntity;

public class CitaMapper {

    public static CitaEntity citaDtoToEntity(CitaDto citaDto){
        return CitaEntity.builder()
                .clienteEntity(citaDto.getClienteEntity())
                .build();
    }

    public static CitaDto citaEntityToDto(CitaEntity citaEntity){
        return CitaDto.builder()
                .clienteEntity(citaEntity.getClienteEntity())
                .build();
    }
}
