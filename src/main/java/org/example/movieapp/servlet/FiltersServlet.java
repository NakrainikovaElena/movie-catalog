package org.example.movieapp.servlet;

import org.example.movieapp.model.Movie;
import org.example.movieapp.service.ActorService;
import org.example.movieapp.service.GenreService;
import org.example.movieapp.service.MovieService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/filters")
public class FiltersServlet extends HttpServlet {

    private GenreService genreService;
    private ActorService actorService;
    private MovieService movieService;

    @Override
    public void init() {
        genreService = new GenreService();
        actorService = new ActorService();
        movieService = new MovieService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String title = request.getParameter("title");

            Integer genreId = request.getParameter("genreId") != null &&
                    !request.getParameter("genreId").isEmpty()
                    ? Integer.parseInt(request.getParameter("genreId"))
                    : null;

            Integer actorId = request.getParameter("actorId") != null &&
                    !request.getParameter("actorId").isEmpty()
                    ? Integer.parseInt(request.getParameter("actorId"))
                    : null;

            request.setAttribute("genres", genreService.getAllGenres());
            request.setAttribute("actors", actorService.getAllActors());

            List<Movie> movies = movieService.filterMovies(title, genreId, actorId);
            request.setAttribute("movies", movies);

            request.getRequestDispatcher("/WEB-INF/views/filters.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Ошибка фильтрации фильмов", e);
        }
    }
}
