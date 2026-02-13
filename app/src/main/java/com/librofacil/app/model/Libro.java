package com.librofacil.app.model;

public class Libro {
    private String titulo;
    private String autor;
    private String genero;
    private boolean disponible;
    private String portadaUrl;

    public Libro(String titulo, String autor, String genero, boolean disponible, String portadaUrl) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.disponible = disponible;
        this.portadaUrl = portadaUrl;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getGenero() { return genero; }
    public boolean isDisponible() { return disponible; }
    public String getPortadaUrl() { return portadaUrl; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}