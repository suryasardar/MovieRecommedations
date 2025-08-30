package com.example.movierec.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private Long id;

    private String title;
    private String genre;

    @Column(name = "movie_rating")
    private double movieRating;

    @Column(name = "release_year")
    private int releaseYear;

    public Movie() {}

    public Movie(String title, String genre, double movieRating, int releaseYear) {
        this.title = title;
        this.genre = genre;
        this.movieRating = movieRating;
        this.releaseYear = releaseYear;
    }

    // getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public double getMovieRating() { return movieRating; }
    public int getReleaseYear() { return releaseYear; }

    // setters
    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setMovieRating(double movieRating) { this.movieRating = movieRating; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
}
