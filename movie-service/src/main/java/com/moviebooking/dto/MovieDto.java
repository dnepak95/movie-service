package com.moviebooking.dto;

import com.moviebooking.entity.MovieEntity;
import com.moviebooking.type.MovieType;
import lombok.Data;

@Data
public class MovieDto {
    String title;
    String genre;
    String type;
    Integer duration;
    String language;
    String description;

    public MovieEntity toEntity(MovieDto dto) {
      return MovieEntity.builder()
                .title(dto.title)
                .genre(dto.genre)
                .type(MovieType.valueOf(dto.type))
                .duration(dto.duration)
                .language(dto.language)
                .description(dto.description)
                .build();

    }

    public MovieDto toDto(MovieEntity entity) {
       MovieDto dto = new MovieDto();
       dto.setTitle(entity.getTitle());
       dto.setGenre(entity.getGenre());
       dto.setType(String.valueOf(entity.getType()));
       dto.setDuration(entity.getDuration());
       dto.setLanguage(entity.getLanguage());
       dto.setDescription(entity.getDescription());

       return dto;
    }
}
