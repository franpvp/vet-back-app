package com.example.gestion_citas.service.impl;

import com.example.gestion_citas.dto.CitaDto;
import com.example.gestion_citas.dto.ClienteDto;
import com.example.gestion_citas.dto.MascotaDto;

import java.util.List;
import java.util.Optional;

public interface CitasService {

    List<CitaDto> obtenerCitas();
    CitaDto obtenerCita(Long id);
    CitaDto crearCita(CitaDto citaDto);
    CitaDto modificarCita(CitaDto citaDto, Long id);
    //Optional<ClienteDto> obtenerPorRut(String rut);
    void eliminarCita(Long id);
}
