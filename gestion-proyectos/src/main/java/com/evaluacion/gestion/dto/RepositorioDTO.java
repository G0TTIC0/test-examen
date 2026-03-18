package com.evaluacion.gestion.dto;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class RepositorioDTO {
    private String nombre;
    private String descripcion;
    private String url;
    private String lenguaje;

    public RepositorioDTO(String nombre, String descripcion, String url, String lenguaje) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.url = url;
        this.lenguaje = lenguaje;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getUrl() { return url; }
    public String getLenguaje() { return lenguaje; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setUrl(String url) { this.url = url; }
    public void setLenguaje(String lenguaje) { this.lenguaje = lenguaje; }
}