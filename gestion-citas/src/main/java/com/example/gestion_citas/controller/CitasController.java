package com.example.gestion_citas.controller;

import com.example.gestion_citas.dto.CitaDto;
import com.example.gestion_citas.dto.ClienteDto;
import com.example.gestion_citas.dto.EliminarCitaDto;
import com.example.gestion_citas.feign.ClienteFeign;
import com.example.gestion_citas.service.impl.CitasService;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/citas/v1")
public class CitasController {

    private final CitasService citasService;
    private final ClienteFeign clienteFeign;

    public CitasController(CitasService citasService, ClienteFeign clienteFeign) {
        this.citasService = citasService;
        this.clienteFeign = clienteFeign;
    }

    @GetMapping
    public ResponseEntity<List<CitaDto>> obtenerCitas(){
        List<CitaDto> citaDtos = citasService.obtenerCitas();
        return ResponseEntity.ok(citaDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaDto> obtenerCitaById(@PathVariable Long id){
        CitaDto citaDto = citasService.obtenerCita(id);
        return ResponseEntity.ok(citaDto);
    }

    @PostMapping("/crearCita")
    public ResponseEntity<CitaDto> crearCita(@RequestBody CitaDto citaDto){
        CitaDto citaDtoCreada = citasService.crearCita(citaDto);
        return ResponseEntity.ok(citaDtoCreada);
    }

    @PutMapping("/crearCita/{id}")
    public ResponseEntity<CitaDto> modificarCita(@RequestBody CitaDto citaDto, @PathVariable Long id){
        CitaDto citaDtoCreada = citasService.modificarCita(citaDto, id);
        return ResponseEntity.ok(citaDtoCreada);
    }

    @GetMapping("/{rut}")
    public ResponseEntity<ClienteDto> obtenerClientePorId(@PathVariable("rut") String rut){
        return clienteFeign.obtenerClientePorRut(rut);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EliminarCitaDto> eliminarCitaById(@PathVariable Long id){
        EliminarCitaDto eliminarCitaDto = new EliminarCitaDto("Cita eliminada exitosamente con id: [{}]" + id);
        citasService.eliminarCita(id);
        return ResponseEntity.ok(eliminarCitaDto);
    }

}
