package org.example.movieapp.servlet;

import org.example.movieapp.model.Movie;
import org.example.movieapp.service.MovieService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/movies")
public class AllMoviesServlet extends HttpServlet {

    private MovieService movieService;

    @Override
    public void init() {
        movieService = new MovieService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Movie> movies = movieService.getAllMovies();

            request.setAttribute("movies", movies);

            request.getRequestDispatcher("/WEB-INF/views/movies.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Ошибка загрузки фильмов", e);
        }
    }
}
