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
import java.util.ArrayList;
import java.util.List;

@WebServlet("/add")
public class AddMovieServlet extends HttpServlet {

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
            request.setAttribute("genres", genreService.getAllGenres());
            request.setAttribute("actors", actorService.getAllActors());

            request.getRequestDispatcher("/WEB-INF/views/add.jsp")
                    .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Ошибка загрузки жанров и актёров", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String title = request.getParameter("title");
            int releaseYear = Integer.parseInt(request.getParameter("releaseYear"));
            int genreId = Integer.parseInt(request.getParameter("genreId"));
            String description = request.getParameter("description");
            double rating = Double.parseDouble(request.getParameter("rating"));

            String[] actorIdsParam = request.getParameterValues("actorIds");
            List<Integer> actorIds = new ArrayList<>();
            if (actorIdsParam != null) {
                for (String idStr : actorIdsParam) {
                    actorIds.add(Integer.parseInt(idStr));
                }
            }

            Movie movie = new Movie();
            movie.setTitle(title);
            movie.setReleaseYear(releaseYear);
            movie.setDescription(description);
            movie.setRating(rating);
            movie.setGenre(genreService.getGenreById(genreId));

            movieService.addMovie(movie, actorIds);

            response.sendRedirect(request.getContextPath() + "/movies");

        } catch (SQLException e) {
            throw new ServletException("Ошибка при добавлении фильма", e);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Неверный формат числа!");
            doGet(request, response);
        }
    }
}
