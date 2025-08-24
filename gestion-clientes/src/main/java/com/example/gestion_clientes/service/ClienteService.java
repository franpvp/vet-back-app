package com.example.gestion_clientes.service;

import com.example.gestion_clientes.dto.ClienteDto;

import java.util.List;

public interface ClienteService {

    List<ClienteDto> obtenerClientes();
    ClienteDto obtenerCliente(Long id);
    ClienteDto crearCliente(ClienteDto clienteDto);
    ClienteDto modificarCliente(ClienteDto clienteDto, Long id);
    void eliminarCliente(Long id);

}
