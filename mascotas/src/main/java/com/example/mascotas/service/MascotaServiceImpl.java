package com.example.mascotas.service;

import com.example.mascotas.dto.MascotaDto;
import com.example.mascotas.exception.MascotaNotFoundException;
import com.example.mascotas.mapper.MascotaMapper;
import com.example.mascotas.persistence.entity.MascotaEntity;
import com.example.mascotas.persistence.repository.MascotaRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class MascotaServiceImpl implements MascotaService{

    private final MascotaRepository mascotaRepository;

    public MascotaServiceImpl(MascotaRepository mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }

    @Override
    public List<MascotaDto> obtenerMascotas() {
        List<MascotaEntity> listaMascotas = mascotaRepository.findAll();

        return listaMascotas.stream()
                .map(MascotaMapper::mascotaEntityToDto)
                .toList();
    }

    @Override
    @Transactional
    public MascotaDto obtenerMascota(Long id) {
        MascotaEntity mascotaEntity = mascotaRepository.findById(id)
                .orElseThrow(() -> new MascotaNotFoundException(id));
        return MascotaMapper.mascotaEntityToDto(mascotaEntity);
    }

    @Override
    public MascotaDto crearMascota(MascotaDto mascotaDto) {
        MascotaEntity mascotaEntity = MascotaMapper.mascotaDtoToEntity(mascotaDto);
        mascotaRepository.save(mascotaEntity);
        return null;
    }

    @Override
    public MascotaDto modificarMascota(MascotaDto mascotaDto, Long id) {
        Optional<MascotaEntity> mascotaEntityOptional = mascotaRepository.findById(id);

        if (!mascotaEntityOptional.isPresent()){
            return null;
        }
        MascotaEntity mascotaEntity = mascotaEntityOptional.get().toBuilder()
                .nombre(mascotaDto.getNombre())
                .edad(mascotaDto.getEdad())
                .peso(mascotaDto.getPeso())
                .build();

        mascotaRepository.save(mascotaEntity);

        return MascotaMapper.mascotaEntityToDto(mascotaEntity);
    }

    @Override
    public void eliminarMascota(Long id) {
        Optional<MascotaEntity> mascotaEntity = mascotaRepository.findById(id);
        if (mascotaEntity.isPresent()){
            mascotaRepository.deleteById(id);
        }
    }
}
