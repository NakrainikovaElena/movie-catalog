package org.example.movieapp.service;

import org.example.movieapp.dao.MovieDAO;
import org.example.movieapp.model.Movie;

import java.sql.SQLException;
import java.util.List;

public class MovieService {
    private MovieDAO movieDAO = new MovieDAO();

    public List<Movie> getAllMovies() throws SQLException {
        return movieDAO.findAll();
    }

    public void addMovie(Movie movie, List<Integer> actorsId) throws SQLException {
        movieDAO.save(movie, actorsId);
    }

    public List<Movie> filterMovies(String title, Integer genreId, Integer actorId) throws SQLException {
        return movieDAO.filter(title, genreId, actorId);
    }

    public void deleteMovie(int movieId) throws SQLException {
        movieDAO.delete(movieId);
    }

    public void editMovie(Movie movie, List<Integer> actorsId) throws SQLException {
        movieDAO.edit(movie, actorsId);
    }
}
