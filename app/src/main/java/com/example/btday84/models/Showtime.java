package com.example.btday84.models;

public class Showtime {
    private String id;
    private String movieId;
    private String theaterId;
    private long startTime; // Timestamp in milliseconds

    public Showtime() {}

    public Showtime(String id, String movieId, String theaterId, long startTime) {
        this.id = id;
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.startTime = startTime;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }
    public String getTheaterId() { return theaterId; }
    public void setTheaterId(String theaterId) { this.theaterId = theaterId; }
    public long getStartTime() { return startTime; }
    public void setStartTime(long startTime) { this.startTime = startTime; }
}