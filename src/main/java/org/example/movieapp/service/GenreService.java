package org.example.movieapp.service;

import org.example.movieapp.dao.GenreDAO;
import org.example.movieapp.model.Genre;

import java.sql.SQLException;
import java.util.List;

public class GenreService {

    private GenreDAO genreDAO = new GenreDAO();

    public List<Genre> getAllGenres() throws SQLException {
        return genreDAO.findAll();
    }

    public Genre getGenreById(int id) throws SQLException {
        return genreDAO.findById(id);
    }
}
