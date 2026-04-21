package com.moviebooking.controller;

import com.moviebooking.dto.MovieDto;
import com.moviebooking.service.MovieService;
import io.micrometer.common.lang.NonNullApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies/")
public class MovieController {
    @Autowired
    MovieService movieService;

    @PostMapping("/addMovie")
    void addMovie(@RequestBody MovieDto movieDto){
        movieService.addMovie(movieDto);
    }

    @GetMapping("/getMovie/{id}")
    ResponseEntity<MovieDto> getMovie(@PathVariable String id){
        MovieDto dto = movieService.getMovie(Long.parseLong(id));
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
}
