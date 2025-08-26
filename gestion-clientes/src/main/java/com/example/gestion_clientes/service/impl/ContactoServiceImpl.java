package com.example.gestion_clientes.service.impl;

import com.example.gestion_clientes.dto.ContactoDto;
import com.example.gestion_clientes.mapper.ContactoMapper;
import com.example.gestion_clientes.persistence.entity.ContactoEntity;
import com.example.gestion_clientes.persistence.repository.ContactoRepository;
import com.example.gestion_clientes.service.ContactoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ContactoServiceImpl implements ContactoService {

    private final ContactoRepository contactoRepository;

    public ContactoServiceImpl(ContactoRepository contactoRepository) {
        this.contactoRepository = contactoRepository;
    }

    @Override
    public List<ContactoDto> obtenerMensajesContacto() {
        List<ContactoEntity> contactoEntityList = contactoRepository.findAll();
        if (contactoEntityList.isEmpty()) {
            log.info("No se han encontrado mensajes de contacto");
            return null;
        }
        return contactoEntityList.stream()
                .map(ContactoMapper::contactoEntityToDto)
                .toList();
    }

    @Override
    public ContactoDto crearMensajeContacto(ContactoDto contactoDto) {
        ContactoEntity contactoEntity = ContactoEntity.builder()
                .nombre(contactoDto.getNombre())
                .asunto(contactoDto.getAsunto())
                .mensaje(contactoDto.getMensaje())
                .telefono(contactoDto.getTelefono())
                .build();

        contactoRepository.save(contactoEntity);
        return ContactoMapper.contactoEntityToDto(contactoEntity);
    }

    @Override
    public ContactoDto obtenerMensajeByIdCliente(Long id) {
        Optional<ContactoEntity> contactoEntity = contactoRepository.findById(id);
        if (!contactoEntity.isPresent()){
            log.info("No se ha encontrado el mensaje del cliente con id: ", id);
        }
        return ContactoMapper.contactoEntityToDto(contactoEntity.get());
    }


    @Override
    public void eliminarMensajeContactoById(Long id) {
        Optional<ContactoEntity> contactoEntity = contactoRepository.findById(id);
        if (!contactoEntity.isPresent()){
            log.info("No se encontrado mensaje con id: ", id);
        }
        contactoRepository.deleteById(id);
    }
}
