package org.example.movieapp.model;

import java.util.List;

public class Movie {

    public Movie() {}

    public Movie(int id, String title, int releaseYear, String description, Genre genre, double rating) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.description = description;
        this.genre = genre;
        this.rating = rating;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getReleaseYear() { return releaseYear; }
    public String getDescription() { return description; }
    public Genre getGenre() { return genre; }
    public double getRating() { return rating; }
    public List<Actor> getActors() { return actors; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    public void setDescription(String description) { this.description = description; }
    public void setGenre(Genre genre) { this.genre = genre; }
    public void setRating(double rating) { this.rating = rating; }
    public void setActors(List<Actor> actors) { this.actors = actors; }

    private int id;
    private String title;
    private int releaseYear;
    private String description;
    private Genre genre;
    private double rating;
    private List<Actor> actors;
}
