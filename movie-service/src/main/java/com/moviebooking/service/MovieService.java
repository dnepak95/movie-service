package com.moviebooking.service;

import com.moviebooking.dto.MovieDto;
import com.moviebooking.entity.MovieEntity;
import com.moviebooking.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class MovieService {

    @Autowired
    MovieRepository repo;

    public void addMovie(MovieDto dto){
        repo.save(dto.toEntity(dto));
    }

    public MovieDto getMovie(long id){
        MovieEntity entity = repo.getById(id);
        MovieDto dto = new MovieDto();
        return dto.toDto(entity);
    }
}
