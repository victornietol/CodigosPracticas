package com.example.SpringBoot_MySQL_UUID_prueba.dto;

import lombok.*;

import java.time.Year;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter @Setter
public class LibroDTO {
    private String titulo;
    private String autor;
    private String editorial;
    private Year anioPublicacion;
}
