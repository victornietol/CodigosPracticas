package com.example.SpringBoot_MySQL_UUID_prueba.service;

import com.example.SpringBoot_MySQL_UUID_prueba.dto.LibroDTO;
import com.example.SpringBoot_MySQL_UUID_prueba.model.LibroModel;

import java.util.List;
import java.util.UUID;

public interface ILibroService {
    List<LibroModel> getAll();
    LibroModel findById(UUID uuid);
    LibroModel findByTitulo(String titulo);
    LibroModel create(LibroDTO libro);
    void deleteByTitulo(String titulo);
    void deleteByUuid(UUID uuid);
}
