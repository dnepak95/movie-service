package com.moviebooking.entity;

import com.moviebooking.type.MovieType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "movies")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "title")
    private String title;

    @Column(name = "genre")
    private String genre;

    @Column(name = "type")
    private MovieType type;

    @Column(name = "duration")
    private Integer duration;   // duration in minutes

    @Column(name = "language")
    private String language;

    @Column(name = "description")
    private String description;

}