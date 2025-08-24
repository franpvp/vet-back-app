package com.example.gestion_clientes.controller;

import com.example.gestion_clientes.dto.ClienteDto;
import com.example.gestion_clientes.dto.EliminarClienteDto;
import com.example.gestion_clientes.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/clientes/v1")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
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
    public ResponseEntity<ClienteDto> obtenerCliente(@PathVariable("id") Long id) {
        ClienteDto clienteDto = clienteService.obtenerCliente(id);
        return ResponseEntity.ok(clienteDto);
    }

    @PostMapping("/crearCliente")
    public ResponseEntity<ClienteDto> crearCliente(@RequestBody ClienteDto clienteDto) {
        ClienteDto clienteDto1 = clienteService.crearCliente(clienteDto);
        return ResponseEntity.ok(clienteDto1);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EliminarClienteDto> eliminarCliente(@PathVariable Long id){
        clienteService.eliminarCliente(id);
        EliminarClienteDto eliminarClienteDto = new EliminarClienteDto("Se ha eliminado al cliente con id: " + id);
        return ResponseEntity.ok(eliminarClienteDto);
    }

}
