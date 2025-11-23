package client;

import java.io.*;
import java.net.*;

public class ClientApp {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 12345;
    
    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;
    
    public ClientApp() {
        connectToServer();
    }
    
    private void connectToServer() {
        try {
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());
            System.out.println("Connected to server");
        } catch (IOException e) {
            System.err.println("Could not connect to server: " + e.getMessage());
            System.exit(1);
        }
    }
    
    public Object sendRequest(String type, Object data) {
        try {
            output.writeObject(new shared.Request(type, data));
            return input.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void closeConnection() {
        try {
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Phương thức mới để mở LoginGUI từ bên ngoài
    public void showLoginGUI() {
        new LoginGUI(this).setVisible(true);
    }
    
    public static void main(String[] args) {
        ClientApp client = new ClientApp();
        client.showLoginGUI();
    }
}