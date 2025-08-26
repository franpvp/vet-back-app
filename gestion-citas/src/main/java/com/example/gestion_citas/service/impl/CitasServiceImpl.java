package com.example.gestion_citas.service.impl;

import com.example.gestion_citas.dto.CitaDto;
import com.example.gestion_citas.enums.Estado;
import com.example.gestion_citas.mapper.CitaMapper;
import com.example.gestion_citas.persistence.entity.CitaEntity;
import com.example.gestion_citas.persistence.repository.CitaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class CitasServiceImpl implements CitasService{

    private final CitaRepository citaRepository;

    @Override
    public List<CitaDto> obtenerCitas() {
        List<CitaEntity> listaCitas = citaRepository.findAll();
        if (listaCitas.isEmpty()){
            return null;
        }

        return listaCitas.stream()
                .map(CitaMapper::citaEntityToDto)
                .toList();
    }

    @Override
    public CitaDto obtenerCita(Long id) {
        Optional<CitaEntity> citaEntity = citaRepository.findById(id);
        if (!citaEntity.isPresent()){
            return null;
        }

        return CitaMapper.citaEntityToDto(citaEntity.get());
    }

    @Override
    public CitaDto crearCita(CitaDto citaDto) {
        CitaEntity citaEntity = CitaEntity.builder()
                .mascotaIds(citaDto.getMascotaIds() == null ? List.of() : new ArrayList<>(citaDto.getMascotaIds()))
                .fechaCita(citaDto.getFechaCita())
                .horaCita(citaDto.getHoraCita())
                .rutCliente(citaDto.getRutCliente())
                .motivoConsulta(citaDto.getMotivoConsulta())
                .estado(Estado.AGENDADA)
                .costoConsulta(citaDto.getCostoConsulta())
                .fechaCreacion(citaDto.getFechaCreacion())
                .build();

        citaRepository.save(citaEntity);
        return CitaMapper.citaEntityToDto(citaEntity);
    }

    @Override
    public CitaDto modificarCita(CitaDto citaDto, Long id) {
        Optional<CitaEntity> citaEntity = citaRepository.findById(id);
        if (!citaEntity.isPresent()){
            return null;
        }
        // Necesito obtener la lista de mascotas a partir del rut del cliente
        CitaEntity citaEntityModificada = CitaEntity.builder()
                .mascotaIds(citaDto.getMascotaIds())
                .fechaCita(citaDto.getFechaCita())
                .horaCita(citaDto.getHoraCita())
                .rutCliente(citaDto.getRutCliente())
                .motivoConsulta(citaDto.getMotivoConsulta())
                .estado(citaDto.getEstado())
                .costoConsulta(citaDto.getCostoConsulta())
                .fechaCreacion(citaDto.getFechaCreacion())
                .build();

        citaRepository.save(citaEntityModificada);
        return CitaMapper.citaEntityToDto(citaEntityModificada);
    }


    @Override
    public void eliminarCita(Long id) {
        Optional<CitaEntity> citaEntity = citaRepository.findById(id);
        if (!citaEntity.isPresent()){
            return;
        }
        citaRepository.deleteById(id);
    }
}
