package com.example.gestion_citas.service.impl;

import com.example.gestion_citas.dto.CitaDto;
import com.example.gestion_citas.mapper.CitaMapper;
import com.example.gestion_citas.persistence.entity.CitaEntity;
import com.example.gestion_citas.persistence.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitasServiceImpl implements CitasService{

    private final CitaRepository citaRepository;

    public CitasServiceImpl(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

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
                .clienteEntity(citaDto.getClienteEntity())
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
        CitaEntity citaEntityModificada = CitaEntity.builder()
                .clienteEntity(citaDto.getClienteEntity())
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
