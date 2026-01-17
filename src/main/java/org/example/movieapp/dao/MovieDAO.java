package org.example.movieapp.dao;

import org.example.movieapp.model.Actor;
import org.example.movieapp.model.Genre;
import org.example.movieapp.model.Movie;

import java.sql.*;
import java.util.*;

public class MovieDAO {

    private ActorDAO actorDAO = new ActorDAO();
    private GenreDAO genreDAO = new GenreDAO();

    public List<Movie> findAll() throws SQLException {
        String sql = "SELECT movie_id, movie_name, release_year, description, genre_id, rating " +
                "FROM movie ORDER BY movie_id DESC";

        List<Movie> movies = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                movies.add(mapRowToMovie(rs));
            }
        }
        return movies;
    }

    public List<Movie> filter(String title, Integer genreId, Integer actorId)
            throws SQLException {

        List<Movie> movies = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT DISTINCT m.movie_id, m.movie_name, m.release_year, " +
                        "m.description, m.genre_id, m.rating " +
                        "FROM movie m "
        );

        if (actorId != null) {
            sql.append("JOIN movie_actor ma ON m.movie_id = ma.movie_id ");
        }

        sql.append("WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (title != null && !title.trim().isEmpty()) {
            sql.append("AND LOWER(m.movie_name) LIKE ? ");
            params.add("%" + title.toLowerCase() + "%");
        }

        if (genreId != null) {
            sql.append("AND m.genre_id = ? ");
            params.add(genreId);
        }

        if (actorId != null) {
            sql.append("AND ma.actor_id = ? ");
            params.add(actorId);
        }

        sql.append("ORDER BY m.movie_id DESC");

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    movies.add(mapRowToMovie(rs));
                }
            }
        }

        return movies;
    }

    public void save(Movie movie, List<Integer> actorIds) throws SQLException {
        String sqlMovie = "INSERT INTO movie (movie_name, release_year, description, genre_id, rating) " +
                "VALUES (?, ?, ?, ?, ?) RETURNING movie_id";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlMovie)) {

            stmt.setString(1, movie.getTitle());
            stmt.setInt(2, movie.getReleaseYear());
            stmt.setString(3, movie.getDescription());
            stmt.setInt(4, movie.getGenre().getId());
            stmt.setDouble(5, movie.getRating());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int movieId = rs.getInt(1);

                String sqlActor = "INSERT INTO movie_actor (movie_id, actor_id) VALUES (?, ?)";
                try (PreparedStatement stmtActor = conn.prepareStatement(sqlActor)) {
                    for (Integer actorId : actorIds) {
                        stmtActor.setInt(1, movieId);
                        stmtActor.setInt(2, actorId);
                        stmtActor.addBatch();
                    }
                    stmtActor.executeBatch();
                }
            }
        }
    }

    public void delete(int movieId) throws SQLException {
        String sqlDeleteActors = "DELETE FROM movie_actor WHERE movie_id = ?";
        String sqlDeleteMovie = "DELETE FROM movie WHERE movie_id = ?";

        try (Connection conn = ConnectionManager.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement stmtActors = conn.prepareStatement(sqlDeleteActors);
                 PreparedStatement stmtMovie = conn.prepareStatement(sqlDeleteMovie)) {

                stmtActors.setInt(1, movieId);
                stmtActors.executeUpdate();

                stmtMovie.setInt(1, movieId);
                int affectedRows = stmtMovie.executeUpdate();

                if (affectedRows == 0) {
                    throw new SQLException("Фильм с ID " + movieId + " не найден.");
                }

                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void edit(Movie movie, List<Integer> actorIds) throws SQLException {
        String sql = "UPDATE movie SET " +
                "movie_name = COALESCE(?, movie_name), " +
                "release_year = COALESCE(?, release_year), " +
                "description = COALESCE(?, description), " +
                "genre_id = COALESCE(?, genre_id), " +
                "rating = COALESCE(?, rating) " +
                "WHERE movie_id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (movie.getTitle() != null) {
                stmt.setString(1, movie.getTitle());
            } else {
                stmt.setNull(1, Types.VARCHAR);
            }

            if (movie.getReleaseYear() != 0) {
                stmt.setInt(2, movie.getReleaseYear());
            } else {
                stmt.setNull(2, Types.INTEGER);
            }

            if (movie.getDescription() != null) {
                stmt.setString(3, movie.getDescription());
            } else {
                stmt.setNull(3, Types.VARCHAR);
            }

            if (movie.getGenre() != null && movie.getGenre().getId() != 0) {
                stmt.setInt(4, movie.getGenre().getId());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }

            if (movie.getRating() != 0) {
                stmt.setDouble(5, movie.getRating());
            } else {
                stmt.setNull(5, Types.DOUBLE);
            }

            stmt.setInt(6, movie.getId());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Фильм с ID " + movie.getId() + " не найден.");
            }

            if (actorIds != null) {
                String deleteActors = "DELETE FROM movie_actor WHERE movie_id = ?";
                try (PreparedStatement stmtDelete = conn.prepareStatement(deleteActors)) {
                    stmtDelete.setInt(1, movie.getId());
                    stmtDelete.executeUpdate();
                }

                String insertActor = "INSERT INTO movie_actor (movie_id, actor_id) VALUES (?, ?)";
                try (PreparedStatement stmtInsert = conn.prepareStatement(insertActor)) {
                    for (Integer actorId : actorIds) {
                        stmtInsert.setInt(1, movie.getId());
                        stmtInsert.setInt(2, actorId);
                        stmtInsert.addBatch();
                    }
                    stmtInsert.executeBatch();
                }
            }
        }
    }

    private Movie mapRowToMovie(ResultSet rs) throws SQLException {
        Movie movie = new Movie();
        movie.setId(rs.getInt("movie_id"));
        movie.setTitle(rs.getString("movie_name"));
        movie.setReleaseYear(rs.getInt("release_year"));
        movie.setDescription(rs.getString("description"));
        movie.setRating(rs.getDouble("rating"));

        int genreId = rs.getInt("genre_id");
        Genre genre = genreDAO.findById(genreId);
        movie.setGenre(genre);

        List<Actor> actors = getActorsForMovie(movie.getId());
        movie.setActors(actors);

        return movie;
    }

    private List<Actor> getActorsForMovie(int movieId) throws SQLException {
        String sql = "SELECT DISTINCT actor_id FROM movie_actor WHERE movie_id=?";
        Set<Integer> actorIds = new HashSet<>();
        List<Actor> actors = new ArrayList<>();

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, movieId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    actorIds.add(rs.getInt("actor_id"));
                }
            }
        }

        for (int actorId : actorIds) {
            Actor actor = actorDAO.findById(actorId);
            if (actor != null) actors.add(actor);
        }

        return actors;
    }
}
