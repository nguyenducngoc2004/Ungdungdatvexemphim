package server;

import java.io.*;
import java.net.*;
import java.util.*;
import shared.Request;

public class ServerApp {
    private static final int PORT = 12345;
    private Database database;
    
    public ServerApp() {
        database = new Database();
    }
    
    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("🎬 Movie Ticket Booking Server started!");
            System.out.println("📍 Port: " + PORT);
            System.out.println("📁 Data directory: " + new File("data").getAbsolutePath());
            System.out.println("⏳ Waiting for clients...");
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("✅ New client connected: " + clientSocket.getInetAddress());
                new ClientHandler(clientSocket, database).start();
            }
        } catch (IOException e) {
            System.err.println("❌ Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        new ServerApp().start();
    }
}

class ClientHandler extends Thread {
    private Socket clientSocket;
    private Database database;
    private ObjectInputStream input;
    private ObjectOutputStream output;
    
    public ClientHandler(Socket socket, Database database) {
        this.clientSocket = socket;
        this.database = database;
    }
    
    public void run() {
        try {
            output = new ObjectOutputStream(clientSocket.getOutputStream());
            input = new ObjectInputStream(clientSocket.getInputStream());
            
            System.out.println("🔄 Client handler started for: " + clientSocket.getInetAddress());
            
            while (true) {
                Request request = (Request) input.readObject();
                System.out.println("📨 Received request: " + request.getType());
                processRequest(request);
            }
        } catch (EOFException e) {
            System.out.println("🔌 Client disconnected: " + clientSocket.getInetAddress());
        } catch (Exception e) {
            System.err.println("❌ Client handler error: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void processRequest(Request request) throws IOException {
        String type = request.getType();
        Object data = request.getData();
        
        switch (type) {
            case "LOGIN":
                handleLogin(data);
                break;
            case "REGISTER":
                handleRegister(data);
                break;
            case "GET_MOVIES":
                handleGetMovies();
                break;
            case "BOOK_TICKET":
                handleBookTicket(data);
                break;
            case "GET_USER_BOOKINGS":
                handleGetUserBookings(data);
                break;
            case "ADD_MOVIE":
                handleAddMovie(data);
                break;
            case "UPDATE_MOVIE":
                handleUpdateMovie(data);
                break;
            case "DELETE_MOVIE":
                handleDeleteMovie(data);
                break;
            case "GET_ALL_BOOKINGS":
                handleGetAllBookings();
                break;
            default:
                System.out.println("❓ Unknown request type: " + type);
        }
    }
    
    private void handleLogin(Object data) throws IOException {
        String[] credentials = (String[]) data;
        String username = credentials[0];
        String password = credentials[1];
        
        System.out.println("🔐 Login attempt: " + username);
        
        User user = database.authenticateUser(username, password);
        output.writeObject(user);
        
        if (user != null) {
            System.out.println("✅ Login successful: " + username);
        } else {
            System.out.println("❌ Login failed: " + username);
        }
    }
    
    private void handleRegister(Object data) throws IOException {
        String[] userData = (String[]) data;
        String username = userData[0];
        String password = userData[1];
        
        System.out.println("📝 Registration attempt: " + username);
        
        boolean success = database.addUser(new User(username, password, false));
        output.writeObject(success);
        
        if (success) {
            System.out.println("✅ Registration successful: " + username);
        } else {
            System.out.println("❌ Registration failed (username exists): " + username);
        }
    }
    
    private void handleGetMovies() throws IOException {
        List<Movie> movies = database.getAllMovies();
        output.writeObject(movies);
        System.out.println("🎥 Sent " + movies.size() + " movies to client");
    }
    
    private void handleBookTicket(Object data) throws IOException {
        Object[] bookingData = (Object[]) data;
        String username = (String) bookingData[0];
        String movieId = (String) bookingData[1];
        int seats = (Integer) bookingData[2];
        
        Movie movie = database.getMovieById(movieId);
        if (movie != null && movie.getAvailableSeats() >= seats) {
            String bookingId = "B" + System.currentTimeMillis();
            double totalPrice = movie.getPrice() * seats;
            Booking booking = new Booking(bookingId, username, movieId, seats, totalPrice);
            boolean success = database.addBooking(booking);
            output.writeObject(success);
            
            if (success) {
                System.out.println("✅ Booking successful: " + username + " booked " + seats + " seats for " + movieId);
            } else {
                System.out.println("❌ Booking failed");
            }
        } else {
            output.writeObject(false);
            System.out.println("❌ Booking failed: Not enough seats or movie not found");
        }
    }
    
    private void handleGetUserBookings(Object data) throws IOException {
        String username = (String) data;
        List<Booking> bookings = database.getUserBookings(username);
        output.writeObject(bookings);
        System.out.println("📋 Sent " + bookings.size() + " bookings for user: " + username);
    }
    
    private void handleAddMovie(Object data) throws IOException {
        Movie movie = (Movie) data;
        boolean success = database.addMovie(movie);
        output.writeObject(success);
        System.out.println("🎬 Add movie: " + (success ? "success" : "failed") + " - " + movie.getTitle());
    }
    
    private void handleUpdateMovie(Object data) throws IOException {
        Movie movie = (Movie) data;
        boolean success = database.updateMovie(movie);
        output.writeObject(success);
        System.out.println("✏️ Update movie: " + (success ? "success" : "failed") + " - " + movie.getTitle());
    }
    
    private void handleDeleteMovie(Object data) throws IOException {
        String movieId = (String) data;
        boolean success = database.deleteMovie(movieId);
        output.writeObject(success);
        System.out.println("🗑️ Delete movie: " + (success ? "success" : "failed") + " - " + movieId);
    }
    
    private void handleGetAllBookings() throws IOException {
        List<Booking> bookings = database.getAllBookings();
        output.writeObject(bookings);
        System.out.println("📊 Sent all bookings: " + bookings.size() + " total");
    }
}