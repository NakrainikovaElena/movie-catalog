package org.example.movieapp.servlet;

import org.example.movieapp.service.MovieService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/delete")
public class DeleteMovieServlet extends HttpServlet {

    private MovieService movieService;

    @Override
    public void init() {
        movieService = new MovieService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam != null && !idParam.isEmpty()) {
            try {
                int movieId = Integer.parseInt(idParam);
                movieService.deleteMovie(movieId);
            } catch (NumberFormatException e) {
                throw new ServletException("Неверный формат ID фильма", e);
            } catch (SQLException e) {
                throw new ServletException("Ошибка при удалении фильма", e);
            }
        }

        response.sendRedirect(request.getContextPath() + "/movies");
    }
}