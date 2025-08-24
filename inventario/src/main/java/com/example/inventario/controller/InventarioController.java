package com.example.inventario.controller;

import com.example.inventario.dto.InventarioDto;
import com.example.inventario.dto.ProductoDto;
import com.example.inventario.dto.ProductoEliminadoDto;
import com.example.inventario.service.InventarioService;
import com.example.inventario.service.ProductoService;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("api/v1")
public class InventarioController {

    private final InventarioService inventarioService;
    private final ProductoService productoService;

    public InventarioController(InventarioService inventarioService, ProductoService productoService) {
        this.inventarioService = inventarioService;
        this.productoService = productoService;
    }

    @GetMapping("/inventario")
    public ResponseEntity<List<InventarioDto>> obtenerInventario(){
        List<InventarioDto> listaInventario = inventarioService.obtenerInventario();

        return ResponseEntity.ok(listaInventario);
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoDto>> obtenerProductos(){
        List<ProductoDto> listaProductos = productoService.obtenerProductos();

        return ResponseEntity.ok(listaProductos);
    }

    @PostMapping("/crearProducto")
    public ResponseEntity<ProductoDto> crearProducto(@RequestBody ProductoDto productoDto){
        ProductoDto productoDtoCreado = productoService.crearProducto(productoDto);

        return ResponseEntity.ok(productoDtoCreado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDto> modificarProducto(@RequestBody ProductoDto productoDto, @PathVariable Long id){
        ProductoDto productoDtoModificado = productoService.modifcarProducto(productoDto, id);

        return ResponseEntity.ok(productoDtoModificado);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductoEliminadoDto> eliminarProducto(@PathVariable Long id) {
        ProductoEliminadoDto productoEliminadoDto = new ProductoEliminadoDto("Producto eliminado con id: [{}]" + id);
        productoService.eliminarProducto(id);

        return ResponseEntity.ok(productoEliminadoDto);



    }


}
