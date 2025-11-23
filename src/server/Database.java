package server;

import java.util.*;
import java.io.*;

public class Database {
    private List<User> users;
    private List<Movie> movies;
    private List<Booking> bookings;
    private final String USERS_FILE = "data/users.dat";
    private final String MOVIES_FILE = "data/movies.dat";
    private final String BOOKINGS_FILE = "data/bookings.dat";
    
    public Database() {
        users = new ArrayList<>();
        movies = new ArrayList<>();
        bookings = new ArrayList<>();
        loadData();
        initializeDefaultData();
    }
    
    private void loadData() {
        // Load users
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USERS_FILE))) {
            users = (List<User>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Could not load users data: " + e.getMessage());
        }
        
        // Load movies
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(MOVIES_FILE))) {
            movies = (List<Movie>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Could not load movies data: " + e.getMessage());
        }
        
        // Load bookings
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(BOOKINGS_FILE))) {
            bookings = (List<Booking>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Could not load bookings data: " + e.getMessage());
        }
    }
    
    private void initializeDefaultData() {
        // Add default admin user if no users exist
        if (users.isEmpty()) {
            users.add(new User("admin", "admin123", true));
            users.add(new User("user", "user123", false));
        }
        
        // Add some default movies if no movies exist
        if (movies.isEmpty()) {
            movies.add(new Movie("M001", "Avatar: The Way of Water", "Action", "3h 12m", "2024-01-15 14:00", 100, 120000));
            movies.add(new Movie("M002", "Black Panther: Wakanda Forever", "Action", "2h 41m", "2024-01-15 17:30", 80, 110000));
            movies.add(new Movie("M003", "The Super Mario Bros. Movie", "Animation", "1h 32m", "2024-01-16 10:00", 120, 90000));
        }
        
        saveData();
    }
    
    public void saveData() {
        // Save users
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
        } catch (Exception e) {
            System.out.println("Could not save users data: " + e.getMessage());
        }
        
        // Save movies
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(MOVIES_FILE))) {
            oos.writeObject(movies);
        } catch (Exception e) {
            System.out.println("Could not save movies data: " + e.getMessage());
        }
        
        // Save bookings
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BOOKINGS_FILE))) {
            oos.writeObject(bookings);
        } catch (Exception e) {
            System.out.println("Could not save bookings data: " + e.getMessage());
        }
    }
    
    // User methods
    public boolean addUser(User user) {
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return false; // Username already exists
            }
        }
        users.add(user);
        saveData();
        return true;
    }
    
    public User authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
    
    // Movie methods
    public List<Movie> getAllMovies() {
        return new ArrayList<>(movies);
    }
    
    public Movie getMovieById(String id) {
        for (Movie movie : movies) {
            if (movie.getId().equals(id)) {
                return movie;
            }
        }
        return null;
    }
    
    public boolean addMovie(Movie movie) {
        movies.add(movie);
        saveData();
        return true;
    }
    
    public boolean updateMovie(Movie updatedMovie) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId().equals(updatedMovie.getId())) {
                movies.set(i, updatedMovie);
                saveData();
                return true;
            }
        }
        return false;
    }
    
    public boolean deleteMovie(String movieId) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId().equals(movieId)) {
                movies.remove(i);
                saveData();
                return true;
            }
        }
        return false;
    }
    
    // Booking methods
    public boolean addBooking(Booking booking) {
        bookings.add(booking);
        
        // Update available seats
        Movie movie = getMovieById(booking.getMovieId());
        if (movie != null) {
            movie.setAvailableSeats(movie.getAvailableSeats() - booking.getSeats());
        }
        
        saveData();
        return true;
    }
    
    public List<Booking> getUserBookings(String username) {
        List<Booking> userBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getUsername().equals(username)) {
                userBookings.add(booking);
            }
        }
        return userBookings;
    }
    
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }
}