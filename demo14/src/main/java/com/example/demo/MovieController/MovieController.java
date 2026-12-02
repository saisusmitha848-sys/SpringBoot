package com.example.demo.MovieController;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    List<Movie> movies = new ArrayList<>();

   
    @GetMapping
    public List<Movie> getAllMovies() {
        return movies;
    }

   
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable int id) {

        for (Movie m : movies) {
            if (m.getMovieId() == id) {
                return m;
            }
        }

        return null;
    }

    
    @GetMapping("/genre")
    public List<Movie> getByGenre(@RequestParam String genre) {

        List<Movie> result = new ArrayList<>();

        for (Movie m : movies) {
            if (m.getGenre().equalsIgnoreCase(genre)) {
                result.add(m);
            }
        }

        return result;
    }

    
    @PostMapping
    public String addMovie(@RequestBody Movie movie) {

        movies.add(movie);

        return "Movie added successfully";
    }

  
    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id,
                              @RequestBody Movie newMovie) {

        for (Movie m : movies) {

            if (m.getMovieId() == id) {

                m.setMovieName(newMovie.getMovieName());
                m.setDirector(newMovie.getDirector());
                m.setGenre(newMovie.getGenre());
                m.setRating(newMovie.getRating());

                return "Movie updated successfully";
            }
        }

        return "Movie not found";
    }

   
    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {

        boolean removed = movies.removeIf(
                m -> m.getMovieId() == id
        );

        if (removed) {
            return "Movie deleted successfully";
        }

        return "Movie not found";
    }
}
