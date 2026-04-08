package com.example.btday84.models;

import java.io.Serializable;
import java.util.List;

public class Movie implements Serializable {
    private String id;
    private String title;
    private String description;
    private String imageUrl;
    private String genre;
    private int duration; // in minutes
    private String author;
    private List<String> showtimes;

    public Movie() {}

    public Movie(String id, String title, String description, String imageUrl, String genre, int duration, String author, List<String> showtimes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.genre = genre;
        this.duration = duration;
        this.author = author;
        this.showtimes = showtimes;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public List<String> getShowtimes() { return showtimes; }
    public void setShowtimes(List<String> showtimes) { this.showtimes = showtimes; }
}