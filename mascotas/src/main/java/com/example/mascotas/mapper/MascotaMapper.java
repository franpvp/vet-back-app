package com.example.mascotas.mapper;

import com.example.mascotas.dto.MascotaDto;
import com.example.mascotas.persistence.entity.MascotaEntity;

public class MascotaMapper {

    public static MascotaDto mascotaEntityToDto(MascotaEntity mascotaEntity){
        return MascotaDto.builder()
                .nombre(mascotaEntity.getNombre())
                .edad(mascotaEntity.getEdad())
                .peso(mascotaEntity.getPeso())
                .idCliente(mascotaEntity.getIdCliente())
                .build();
    }

    public static MascotaEntity mascotaDtoToEntity(MascotaDto mascotaDto){
        return MascotaEntity.builder()
                .nombre(mascotaDto.getNombre())
                .edad(mascotaDto.getEdad())
                .peso(mascotaDto.getPeso())
                .idCliente(mascotaDto.getIdCliente())
                .build();
    }
}
