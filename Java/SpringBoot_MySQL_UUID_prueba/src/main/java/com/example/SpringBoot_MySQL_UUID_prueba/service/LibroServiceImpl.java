package com.example.SpringBoot_MySQL_UUID_prueba.service;

import com.example.SpringBoot_MySQL_UUID_prueba.dto.LibroDTO;
import com.example.SpringBoot_MySQL_UUID_prueba.exceptions.ResourceNotFoundException;
import com.example.SpringBoot_MySQL_UUID_prueba.exceptions.TituloAlreadyExistsException;
import com.example.SpringBoot_MySQL_UUID_prueba.model.LibroModel;
import com.example.SpringBoot_MySQL_UUID_prueba.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class LibroServiceImpl implements ILibroService {

    private final LibroRepository repository;

    public LibroServiceImpl(LibroRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<LibroModel> getAll() {
        return repository.findAll();
    }

    @Override
    public LibroModel findById(UUID uuid) {
        return repository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso no encontrado."));
    }

    @Override
    public LibroModel findByTitulo(String titulo) {
        return repository.findByTitulo(titulo)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso no encontrado."));
    }

    @Override
    public LibroModel create(LibroDTO libroDTO) {
        if (repository.existsByTitulo(libroDTO.getTitulo())) {
            throw new TituloAlreadyExistsException("Libro ya existente: " + libroDTO.getTitulo());
        }

        LibroModel libro = LibroModel.builder()
                .titulo(libroDTO.getTitulo())
                .autor(libroDTO.getAutor())
                .editorial(libroDTO.getEditorial())
                .anioPublicacion(libroDTO.getAnioPublicacion())
                .build();
        return repository.save(libro);
    }

    @Override
    @Transactional
    public void deleteByTitulo(String titulo) {
        if (!repository.existsByTitulo(titulo)) {
            throw new ResourceNotFoundException("Recurso no encontrado para eliminacion.");
        }
        repository.deleteByTitulo(titulo);
    }

    @Override
    @Transactional
    public void deleteByUuid(UUID uuid) {
        if (!repository.existsById(uuid)) {
            throw new ResourceNotFoundException("Recurso no encontrado para eliminacion.");
        }
        repository.deleteById(uuid);
    }
}
