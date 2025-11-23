package server;

import java.io.Serializable;

public class Booking implements Serializable {
    private String id;
    private String username;
    private String movieId;
    private int seats;
    private double totalPrice;
    
    public Booking(String id, String username, String movieId, int seats, double totalPrice) {
        this.id = id;
        this.username = username;
        this.movieId = movieId;
        this.seats = seats;
        this.totalPrice = totalPrice;
    }
    
    // Getters
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getMovieId() { return movieId; }
    public int getSeats() { return seats; }
    public double getTotalPrice() { return totalPrice; }
}