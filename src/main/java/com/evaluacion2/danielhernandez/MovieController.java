package com.evaluacion2.danielhernandez;

import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
public class MovieController {
    private List<Movie> movies = new ArrayList<Movie>();

    public MovieController()
    {
        movies.add(new Movie(0, "pelicula 1", 2001, "director 1", "genero 1", "sinopsis 1"));
        movies.add(new Movie(1, "pelicula 2", 2002, "director 2", "genero 2", "sinopsis 2"));
        movies.add(new Movie(2, "pelicula 3", 2003, "director 3", "genero 3", "sinopsis 3"));
        movies.add(new Movie(3, "pelicula 4", 2004, "director 4", "genero 4", "sinopsis 4"));
        movies.add(new Movie(4, "pelicula 5", 2005, "director 5", "genero 5", "sinopsis 5"));
    }

    @GetMapping("/peliculas")
    public List<Movie> getMovie() {
        return movies;
    }
    
    @GetMapping("/peliculas/{id}")
    public Movie getMovieById(@PathVariable int id) {
        return movies.get(id);
    }
    
}
