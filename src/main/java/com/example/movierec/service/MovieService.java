package com.example.movierec.service;

import com.example.movierec.entity.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class MovieService {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("movierecPU");

    public List<Movie> getMovies(String genre, double rating) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                    "SELECT m FROM Movie m WHERE m.genre = :genre AND m.movieRating >= :rating",
                    Movie.class
            )
            .setParameter("genre", genre)
            .setParameter("rating", rating)
            .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Movie> getMoviesByGenreRatingAndYear(String genre, double rating, int year) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                    "SELECT m FROM Movie m WHERE m.genre = :genre AND m.movieRating >= :rating AND m.releaseYear = :year",
                    Movie.class
            )
            .setParameter("genre", genre)
            .setParameter("rating", rating)
            .setParameter("year", year)
            .getResultList();
        } finally {
            em.close();
        }
    }
}
