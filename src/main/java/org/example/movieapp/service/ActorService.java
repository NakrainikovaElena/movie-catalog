package org.example.movieapp.service;

import org.example.movieapp.dao.ActorDAO;
import org.example.movieapp.model.Actor;

import java.sql.SQLException;
import java.util.List;

public class ActorService {

    private ActorDAO actorDAO = new ActorDAO();

    public List<Actor> getAllActors() throws SQLException {
        return actorDAO.findAll();
    }
}
