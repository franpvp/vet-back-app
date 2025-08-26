package com.example.gestion_clientes.service.impl;

import com.example.gestion_clientes.dto.ClienteDto;
import com.example.gestion_clientes.mapper.ClienteMapper;
import com.example.gestion_clientes.persistence.entity.ClienteEntity;
import com.example.gestion_clientes.persistence.repository.ClienteRepository;
import com.example.gestion_clientes.service.ClienteService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<ClienteDto> obtenerClientes() {
        try {
            List<ClienteEntity> listaClientes = clienteRepository.findAll();
            return listaClientes.stream()
                    .map(ClienteMapper::clienteEntityToDto)
                    .toList();
        } catch (Exception ex) {
            log.error("No se encontraron clientes en la BD");
            return Collections.emptyList();
        }
    }

    @Override
    public ClienteDto obtenerCliente(Long id) {
        try {
            Optional<ClienteEntity> clienteEntity = clienteRepository.findById(id);
            if (clienteEntity.isEmpty()) {
                log.error("No se ha encontrado al cliente con id [{}]", id);
            }
            return ClienteMapper.clienteEntityToDto(clienteEntity.get());
        } catch (Exception ex) {
            log.error("Excepcion al consultar id de cliente");
            return null;
        }

    }

    @Transactional
    public ClienteDto crearCliente(ClienteDto dto){
        if (dto == null) throw new IllegalArgumentException("Body requerido");

        // mapear a entity y forzar INSERT
        ClienteEntity entity = ClienteMapper.clienteDtoToEntity(dto);
        entity.setId(null);

        ClienteEntity saved = clienteRepository.save(entity);
        // IMPORTANT: saved no debe ser null. Si fuese null, algo raro pasa en tu repo/tx.
        return ClienteMapper.clienteEntityToDto(saved);
    }

    @Override
    public ClienteDto modificarCliente(ClienteDto clienteDto, Long id) {
        Optional<ClienteEntity> clienteEntityOptional = clienteRepository.findById(id);
        if (!clienteEntityOptional.isPresent()){
            return null;
        }
        ClienteEntity entity = clienteEntityOptional.get().toBuilder()
                .rut(clienteDto.getRut())
                .nombre(clienteDto.getNombre())
                .apellidoPaterno(clienteDto.getApellidoPaterno())
                .apellidoMaterno(clienteDto.getApellidoMaterno())
                .edad(clienteDto.getEdad())
                .numeroContacto(clienteDto.getNumeroContacto())
                .build();
        clienteRepository.save(entity);

        return ClienteMapper.clienteEntityToDto(entity);
    }

    @Override
    public void eliminarCliente(Long id) {
        Optional<ClienteEntity> clienteEntityOptional = clienteRepository.findById(id);
        if(clienteEntityOptional.isPresent()) {
            clienteRepository.deleteById(id);
        }
    }

}
