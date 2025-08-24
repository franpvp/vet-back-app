package com.example.mascotas.service;

import com.example.mascotas.dto.MascotaDto;

import java.util.List;

public interface MascotaService {

    List<MascotaDto> obtenerMascotas();
    MascotaDto obtenerMascota(Long id);
    MascotaDto crearMascota(MascotaDto mascotaDto);
    MascotaDto modificarMascota(MascotaDto mascotaDto, Long id);
    void eliminarMascota(Long id);



}
