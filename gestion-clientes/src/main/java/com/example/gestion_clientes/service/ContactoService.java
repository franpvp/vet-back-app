package com.example.gestion_clientes.service;

import com.example.gestion_clientes.dto.ContactoDto;

import java.util.List;

public interface ContactoService {

    List<ContactoDto> obtenerMensajesContacto();
    ContactoDto crearMensajeContacto(ContactoDto contactoDto);
    ContactoDto obtenerMensajeByIdCliente(Long id);
    void eliminarMensajeContactoById(Long id);

}
