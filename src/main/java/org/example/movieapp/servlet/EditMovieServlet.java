package org.example.movieapp.servlet;

import org.example.movieapp.model.Actor;
import org.example.movieapp.model.Genre;
import org.example.movieapp.model.Movie;
import org.example.movieapp.service.ActorService;
import org.example.movieapp.service.GenreService;
import org.example.movieapp.service.MovieService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/edit")
public class EditMovieServlet extends HttpServlet {

    private MovieService movieService = new MovieService();
    private GenreService genreService = new GenreService();
    private ActorService actorService = new ActorService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/movies");
            return;
        }

        try {
            int movieId = Integer.parseInt(idParam);
            Movie movie = null;

            for (Movie m : movieService.getAllMovies()) {
                if (m.getId() == movieId) {
                    movie = m;
                    break;
                }
            }

            if (movie == null) {
                response.sendRedirect(request.getContextPath() + "/movies");
                return;
            }

            List<Genre> genres = genreService.getAllGenres();
            List<Actor> actors = actorService.getAllActors();

            request.setAttribute("movie", movie);
            request.setAttribute("genres", genres);
            request.setAttribute("actors", actors);

            request.getRequestDispatcher("/WEB-INF/views/edit.jsp").forward(request, response);

        } catch (NumberFormatException | SQLException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/movies");
        }
    }
}
