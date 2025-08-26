package com.example.mascotas.controller;

import com.example.mascotas.dto.EliminarMascotaDto;
import com.example.mascotas.dto.MascotaDto;
import com.example.mascotas.persistence.entity.MascotaEntity;
import com.example.mascotas.service.MascotaService;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class MascotaController {

    private final MascotaService mascotaService;

    public MascotaController(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @GetMapping
    public ResponseEntity<List<MascotaDto>> obtenerMascotas() {
        List<MascotaDto> listaMascotas = mascotaService.obtenerMascotas();
        return ResponseEntity.ok(listaMascotas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MascotaDto> obtenerMascota(@PathVariable Long id) {
        MascotaDto mascotaDto = mascotaService.obtenerMascota(id);
        return ResponseEntity.ok(mascotaDto);
    }

    @PostMapping("/crearMascota")
    public ResponseEntity<MascotaDto> crearMascota(@RequestBody MascotaDto mascotaDto) {
        MascotaDto mascotaDtoCreado = mascotaService.crearMascota(mascotaDto);
        return ResponseEntity.ok(mascotaDtoCreado);
    }

    @PutMapping()
    public ResponseEntity<MascotaDto> modificarMascota(@NotNull @RequestBody MascotaDto mascotaDto, @PathVariable("{id}") Long id){
        MascotaDto mascotaDtoAModificada = mascotaService.modificarMascota(mascotaDto, id);

        return ResponseEntity.ok(mascotaDtoAModificada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EliminarMascotaDto> eliminarMascota(@NotNull @PathVariable Long id) {
        EliminarMascotaDto eliminarMascotaDto = new EliminarMascotaDto("Se ha eliminado la mascota con id [{}]" + id);
        mascotaService.eliminarMascota(id);

        return ResponseEntity.ok(eliminarMascotaDto);
    }
}
