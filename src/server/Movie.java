package server;

import java.io.Serializable;

public class Movie implements Serializable {
    private String id;
    private String title;
    private String genre;
    private String duration;
    private String showTime;
    private int availableSeats;
    private double price;
    
    public Movie(String id, String title, String genre, String duration, String showTime, int availableSeats, double price) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.showTime = showTime;
        this.availableSeats = availableSeats;
        this.price = price;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getDuration() { return duration; }
    public String getShowTime() { return showTime; }
    public int getAvailableSeats() { return availableSeats; }
    public double getPrice() { return price; }
    
    public void setAvailableSeats(int seats) { this.availableSeats = seats; }
}