package com.example.gestion_clientes.controller;

import com.example.gestion_clientes.dto.ClienteDto;
import com.example.gestion_clientes.dto.ContactoDto;
import com.example.gestion_clientes.dto.EliminarClienteDto;
import com.example.gestion_clientes.exception.MensajeNotFoundException;
import com.example.gestion_clientes.service.ClienteService;
import com.example.gestion_clientes.service.ContactoService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/clientes/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class ClienteController {

    private final ClienteService clienteService;

    private final ContactoService contactoService;

    public ClienteController(ClienteService clienteService, ContactoService contactoService) {
        this.clienteService = clienteService;
        this.contactoService = contactoService;
    }

    @GetMapping
    public ResponseEntity<List<ClienteDto>> obtenerClientes() {
        List<ClienteDto> listaClientes = clienteService.obtenerClientes();
        if (!listaClientes.isEmpty() && listaClientes != null) {
            return ResponseEntity.ok(listaClientes);
        }
        return null;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDto> obtenerCliente(@PathVariable Long id) {
        ClienteDto clienteDto = clienteService.obtenerCliente(id);
        return ResponseEntity.ok(clienteDto);
    }

    @GetMapping("/contacto")
    public ResponseEntity<List<ContactoDto>> obtenerMensajesContacto(){
        List<ContactoDto> contactoDtoList = contactoService.obtenerMensajesContacto();
        if (contactoDtoList == null){
            throw new MensajeNotFoundException("Excepcion MensajeNotFoundException no se encontraron mensajes");
        }
        return ResponseEntity.ok(contactoDtoList);
    }

    @GetMapping("/contacto/{id}")
    public ResponseEntity<ContactoDto> obtenerMensajeContactoByIdCliente(@PathVariable Long id){
        ContactoDto contactoDto = contactoService.obtenerMensajeByIdCliente(id);
        if (contactoDto == null){
            throw new MensajeNotFoundException("Excepcion MensajeNotFoundException");
        }
        return ResponseEntity.ok(contactoDto);
    }

    @PostMapping("/contacto/crearMensaje")
    public ResponseEntity<ContactoDto> crearMensajeContacto(ContactoDto contactoDto){
        ContactoDto contactoDtoCreado = contactoService.crearMensajeContacto(contactoDto);
        return ResponseEntity.ok(contactoDtoCreado);
    }

    @PostMapping("/crearCliente")
    public ResponseEntity<ClienteDto> crearCliente(@RequestBody ClienteDto clienteDto) {
        ClienteDto clienteDtoCreado = clienteService.crearCliente(clienteDto);
        return ResponseEntity.created(URI.create("/api/clientes/v1/" + clienteDtoCreado.getId()))
                .body(clienteDtoCreado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EliminarClienteDto> eliminarCliente(@PathVariable Long id){
        clienteService.eliminarCliente(id);
        EliminarClienteDto eliminarClienteDto = new EliminarClienteDto("Se ha eliminado al cliente con id: " + id);
        return ResponseEntity.ok(eliminarClienteDto);
    }
}
