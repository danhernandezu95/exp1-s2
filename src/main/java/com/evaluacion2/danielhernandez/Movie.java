package com.evaluacion2.danielhernandez;

public class Movie {
    private int movieId;
    private String titulo;
    private int anio;
    private String director;
    private String genero;
    private String sinopsis;

    public Movie(int id, String titulo, int anio, String director, String genero, String sinopsis)
    {
        this.movieId = id;
        this.titulo = titulo;
        this.anio = anio;
        this. director = director;
        this.genero = genero;
        this.sinopsis = sinopsis;
    }

    public int getId() { return movieId; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public String getDirector() { return director; }
    public String getGenero() { return genero; }
    public String getSinopsis() { return sinopsis; }
}
