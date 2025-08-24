package com.example.gestion_citas.service.impl;

import com.example.gestion_citas.dto.CitaDto;

import java.util.List;

public interface CitasService {

    List<CitaDto> obtenerCitas();
    CitaDto obtenerCita(Long id);
    CitaDto crearCita(CitaDto citaDto);
    CitaDto modificarCita(CitaDto citaDto, Long id);
    void eliminarCita(Long id);
}
