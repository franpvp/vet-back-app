package com.example.gestion_clientes.mapper;

import com.example.gestion_clientes.dto.ContactoDto;
import com.example.gestion_clientes.persistence.entity.ContactoEntity;

public class ContactoMapper {

    public static ContactoEntity contactoDtoToEntity(ContactoDto contactoDto){
        return ContactoEntity.builder()
                .nombre(contactoDto.getNombre())
                .asunto(contactoDto.getAsunto())
                .mensaje(contactoDto.getMensaje())
                .telefono(contactoDto.getTelefono())
                .build();
    }

    public static ContactoDto contactoEntityToDto(ContactoEntity contactoEntity){
        return ContactoDto.builder()
                .nombre(contactoEntity.getNombre())
                .asunto(contactoEntity.getAsunto())
                .mensaje(contactoEntity.getMensaje())
                .telefono(contactoEntity.getTelefono())
                .build();
    }
}
