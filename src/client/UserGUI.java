package client;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class UserGUI extends JFrame {
    private ClientApp client;
    private server.User user;
    private JTable movieTable;
    private DefaultTableModel movieTableModel;
    
    public UserGUI(ClientApp client, server.User user) {
        this.client = client;
        this.user = user;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Movie Ticket Booking - " + user.getUsername());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Main panel với background gradient
        GradientPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        
        // Content panel
        JPanel contentPanel = createContentPanel();
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        
        loadMovies();
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("DANH SÁCH PHIM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);
        
        JLabel userLabel = new JLabel("User: " + user.getUsername());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        userLabel.setForeground(Color.WHITE);
        
        JButton viewBookingsButton = createStyledButton("Vé Đã Đặt", new Color(255, 193, 7));
        JButton logoutButton = createStyledButton("Đăng Xuất", new Color(244, 67, 54));
        
        userPanel.add(userLabel);
        userPanel.add(viewBookingsButton);
        userPanel.add(logoutButton);
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(userPanel, BorderLayout.EAST);
        
        // Event handlers
        viewBookingsButton.addActionListener(e -> viewBookings());
        logoutButton.addActionListener(e -> logout());
        
        return panel;
    }
    
    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // Movie table với styling - ĐÃ SỬA: Loại bỏ icon
        String[] columns = {"Mã Phim", "Tên Phim", "Thể Loại", "Thời Lượng", "Suất Chiếu", "Ghế Trống", "Giá Vé"};
        movieTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        movieTable = new JTable(movieTableModel);
        
        // Styling cho table
        movieTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        movieTable.setRowHeight(35);
        movieTable.setSelectionBackground(new Color(0, 150, 255, 100));
        movieTable.setSelectionForeground(Color.BLACK);
        movieTable.setGridColor(new Color(200, 200, 200, 100));
        movieTable.setShowGrid(true);
        
        // Header styling
        JTableHeader header = movieTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);
        
        JScrollPane tableScrollPane = new JScrollPane(movieTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 1));
        tableScrollPane.getViewport().setBackground(new Color(255, 255, 255, 150));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JButton bookButton = createStyledButton("ĐẶT VÉ NGAY", new Color(76, 175, 80));
        bookButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        bookButton.setPreferredSize(new Dimension(200, 50));
        
        buttonPanel.add(bookButton);
        
        panel.add(tableScrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Event handlers
        bookButton.addActionListener(e -> bookTicket());
        
        return panel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(color.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(color.brighter());
                } else {
                    g2.setColor(color);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2.drawString(getText(), x, y);
                
                g2.dispose();
            }
        };
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void loadMovies() {
        Object result = client.sendRequest("GET_MOVIES", null);
        if (result instanceof List) {
            List<server.Movie> movies = (List<server.Movie>) result;
            movieTableModel.setRowCount(0);
            
            for (server.Movie movie : movies) {
                Object[] row = {
                    movie.getId(),
                    movie.getTitle(),
                    movie.getGenre(),
                    movie.getDuration(),
                    movie.getShowTime(),
                    movie.getAvailableSeats(),
                    String.format("%,.0f VND", movie.getPrice())
                };
                movieTableModel.addRow(row);
            }
        }
    }
    
    private void bookTicket() {
        int selectedRow = movieTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Vui lòng chọn một phim để đặt vé!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String movieId = (String) movieTableModel.getValueAt(selectedRow, 0);
        String movieTitle = (String) movieTableModel.getValueAt(selectedRow, 1);
        int availableSeats = (Integer) movieTableModel.getValueAt(selectedRow, 5);
        
        // Custom booking dialog - ĐÃ SỬA: Loại bỏ icon
        JDialog bookingDialog = new JDialog(this, "Đặt Vé", true);
        bookingDialog.setSize(400, 300);
        bookingDialog.setLocationRelativeTo(this);
        bookingDialog.setLayout(new BorderLayout());
        
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("ĐẶT VÉ: " + movieTitle, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(new Color(0, 100, 200));
        
        JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        infoPanel.setBackground(Color.WHITE);
        
        infoPanel.add(createInfoLabel("Mã phim:"));
        infoPanel.add(createInfoValue(movieId));
        infoPanel.add(createInfoLabel("Ghế trống:"));
        infoPanel.add(createInfoValue(String.valueOf(availableSeats)));
        infoPanel.add(createInfoLabel("Giá vé:"));
        infoPanel.add(createInfoValue(String.format("%,.0f VND", getMoviePrice(movieId))));
        
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBackground(Color.WHITE);
        inputPanel.add(new JLabel("Số lượng vé:"));
        
        JSpinner seatSpinner = new JSpinner(new SpinnerNumberModel(1, 1, availableSeats, 1));
        seatSpinner.setPreferredSize(new Dimension(80, 30));
        inputPanel.add(seatSpinner);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Color.WHITE);
        
        JButton confirmButton = createStyledButton("Xác Nhận", new Color(76, 175, 80));
        JButton cancelButton = createStyledButton("Hủy", new Color(244, 67, 54));
        
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);
        
        contentPanel.add(titleLabel, BorderLayout.NORTH);
        contentPanel.add(infoPanel, BorderLayout.CENTER);
        contentPanel.add(inputPanel, BorderLayout.SOUTH);
        
        bookingDialog.add(contentPanel, BorderLayout.CENTER);
        bookingDialog.add(buttonPanel, BorderLayout.SOUTH);
        
        confirmButton.addActionListener(e -> {
            int seats = (Integer) seatSpinner.getValue();
            processBooking(movieId, movieTitle, seats);
            bookingDialog.dispose();
        });
        
        cancelButton.addActionListener(e -> bookingDialog.dispose());
        
        bookingDialog.setVisible(true);
    }
    
    private double getMoviePrice(String movieId) {
        Object result = client.sendRequest("GET_MOVIES", null);
        if (result instanceof List) {
            List<server.Movie> movies = (List<server.Movie>) result;
            for (server.Movie movie : movies) {
                if (movie.getId().equals(movieId)) {
                    return movie.getPrice();
                }
            }
        }
        return 0;
    }
    
    private JLabel createInfoLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return label;
    }
    
    private JLabel createInfoValue(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setForeground(new Color(100, 100, 100));
        return label;
    }
    
    private void processBooking(String movieId, String movieTitle, int seats) {
        Object result = client.sendRequest("BOOK_TICKET", new Object[]{user.getUsername(), movieId, seats});
        
        if (result instanceof Boolean && (Boolean) result) {
            showMessage("Đặt vé thành công!\nPhim: " + movieTitle + "\nSố lượng: " + seats + " vé", 
                       "Thành Công", JOptionPane.INFORMATION_MESSAGE);
            loadMovies();
        } else {
            showMessage("Đặt vé thất bại! Vui lòng thử lại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void viewBookings() {
        Object result = client.sendRequest("GET_USER_BOOKINGS", user.getUsername());
        if (result instanceof List) {
            List<server.Booking> bookings = (List<server.Booking>) result;
            
            String[] columns = {"Mã vé", "Mã phim", "Số lượng vé", "Tổng tiền"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            for (server.Booking booking : bookings) {
                Object[] row = {
                    booking.getId(),
                    booking.getMovieId(),
                    booking.getSeats(),
                    String.format("%,.0f VND", booking.getTotalPrice())
                };
                model.addRow(row);
            }
            
            JTable table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);
            
            JOptionPane.showMessageDialog(this, scrollPane, "Vé đã đặt", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn đăng xuất?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginGUI(client).setVisible(true);
        }
    }
    
    private void showMessage(String message, String title, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }
}