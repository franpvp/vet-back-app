package com.example.gestion_clientes.mapper;

import com.example.gestion_clientes.dto.ClienteDto;
import com.example.gestion_clientes.persistence.entity.ClienteEntity;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public static ClienteEntity clienteDtoToEntity(ClienteDto clienteDto){
        return ClienteEntity.builder()
                .rut(clienteDto.getRut())
                .nombre(clienteDto.getNombre())
                .apellidoPaterno(clienteDto.getApellidoPaterno())
                .apellidoMaterno(clienteDto.getApellidoMaterno())
                .edad(clienteDto.getEdad())
                .numeroContacto(clienteDto.getNumeroContacto())
                .build();
    }

    public static ClienteDto clienteEntityToDto(ClienteEntity clienteEntity){
        return ClienteDto.builder()
                .rut(clienteEntity.getRut())
                .nombre(clienteEntity.getNombre())
                .apellidoPaterno(clienteEntity.getApellidoPaterno())
                .apellidoMaterno(clienteEntity.getApellidoMaterno())
                .edad(clienteEntity.getEdad())
                .numeroContacto(clienteEntity.getNumeroContacto())
                .build();
    }
}
