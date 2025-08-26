package com.example.gestion_citas.feign;

import com.example.gestion_citas.dto.ClienteDto;
import com.example.gestion_citas.dto.UsuarioDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "cliente-service", url = "http://localhost:8080/api/clientes/v1")
public interface ClienteFeign {

    @GetMapping("/{id}")
    ResponseEntity<UsuarioDto> obtenerUsuario(@PathVariable Long idUsuario);

    @GetMapping("/{rut}")
    ResponseEntity<ClienteDto> obtenerClientePorRut(@RequestParam("rut") String rut);

}
