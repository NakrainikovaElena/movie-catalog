package org.example.movieapp.servlet;

import org.example.movieapp.model.Movie;
import org.example.movieapp.service.ActorService;
import org.example.movieapp.service.GenreService;
import org.example.movieapp.service.MovieService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/save-edit")
public class SaveEditMovieServlet extends HttpServlet {

    private MovieService movieService = new MovieService();
    private GenreService genreService = new GenreService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            int movieId = Integer.parseInt(request.getParameter("id"));
            String title = request.getParameter("title");
            String releaseYearParam = request.getParameter("releaseYear");
            String description = request.getParameter("description");
            String genreIdParam = request.getParameter("genreId");
            String ratingParam = request.getParameter("rating");
            String[] actorIdsParam = request.getParameterValues("actorIds");

            Movie movie = new Movie();
            movie.setId(movieId);

            if (title != null && !title.isEmpty()) {
                movie.setTitle(title);
            }

            if (releaseYearParam != null && !releaseYearParam.isEmpty()) {
                movie.setReleaseYear(Integer.parseInt(releaseYearParam));
            }

            if (description != null && !description.isEmpty()) {
                movie.setDescription(description);
            }

            if (genreIdParam != null && !genreIdParam.isEmpty()) {
                int genreId = Integer.parseInt(genreIdParam);
                movie.setGenre(genreService.getGenreById(genreId));
            }

            if (ratingParam != null && !ratingParam.isEmpty()) {
                movie.setRating(Double.parseDouble(ratingParam));
            }

            List<Integer> actorIds = new ArrayList<>();
            if (actorIdsParam != null) {
                for (String actorIdStr : actorIdsParam) {
                    actorIds.add(Integer.parseInt(actorIdStr));
                }
            }

            movieService.editMovie(movie, actorIds);

            response.sendRedirect(request.getContextPath() + "/movies");

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/movies");
        }
    }
}