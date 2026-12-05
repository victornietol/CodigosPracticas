package com.example.SpringBoot_MySQL_UUID_prueba.controller;

import com.example.SpringBoot_MySQL_UUID_prueba.dto.LibroDTO;
import com.example.SpringBoot_MySQL_UUID_prueba.model.LibroModel;
import com.example.SpringBoot_MySQL_UUID_prueba.service.ILibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    private final ILibroService service;

    public LibroController(ILibroService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> get(@RequestParam(required = false) String titulo) {
        if (titulo != null) {
            return ResponseEntity.ok(service.findByTitulo(titulo));
        }
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<LibroModel> getByUuid(@PathVariable UUID uuid) {
        return ResponseEntity.ok(service.findById(uuid));
    }

    @PostMapping
    public ResponseEntity<LibroModel> create(@RequestBody LibroDTO libroDTO) {
        LibroModel libroCreated = service.create(libroDTO);
        return ResponseEntity.created(URI.create("api/v1/libros/" + libroCreated.getUuid()))
                .body(libroCreated);
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteByUuid(@PathVariable UUID uuid) {
        service.deleteByUuid(uuid);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteByTitulo(@RequestParam String titulo) {
        service.deleteByTitulo(titulo);
        return  ResponseEntity.noContent().build();
    }
}
