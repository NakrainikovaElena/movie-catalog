package org.example.movieapp.dao;

import org.example.movieapp.model.Actor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActorDAO {

    public List<Actor> findAll() throws SQLException {
        List<Actor> actors = new ArrayList<>();
        String sql = "SELECT actor_id, actor_name FROM actor ORDER BY actor_name";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Actor actor = new Actor();
                actor.setId(rs.getInt("actor_id"));
                actor.setName(rs.getString("actor_name"));
                actors.add(actor);
            }
        }
        return actors;
    }

    public Actor findById(int id) throws SQLException {
        String sql = "SELECT actor_id, actor_name FROM actor WHERE actor_id = ?";

        try (Connection conn = ConnectionManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Actor actor = new Actor();
                    actor.setId(rs.getInt("actor_id"));
                    actor.setName(rs.getString("actor_name"));
                    return actor;
                } else {
                    return null;
                }
            }
        }
    }

}
