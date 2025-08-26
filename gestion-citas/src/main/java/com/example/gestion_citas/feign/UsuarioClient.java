package com.example.gestion_citas.feign;

import com.example.gestion_citas.dto.UsuarioDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuario-service", url = "http://localhost:8081/api/v1/usuarios")
public interface UsuarioClient {

    // Validamos si el usuario existe en el microservicio que gestiona a los usuarios
    @GetMapping("/{id}")
    ResponseEntity<UsuarioDto> obtenerUsuario(@PathVariable Long idUsuario);


}
