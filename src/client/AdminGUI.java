package client;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.*;

public class AdminGUI extends JFrame {
    private ClientApp client;
    private server.User user;
    private JTable movieTable;
    private DefaultTableModel movieTableModel;
    private JTable bookingTable;
    private DefaultTableModel bookingTableModel;
    
    public AdminGUI(ClientApp client, server.User user) {
        this.client = client;
        this.user = user;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Movie Ticket Booking - Admin Panel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(248, 250, 252));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        
        // Main content với tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setForeground(new Color(41, 128, 185));
        
        // Tab quản lý phim - ĐÃ SỬA: Loại bỏ icon
        JPanel moviesPanel = createMoviesPanel();
        tabbedPane.addTab("Quản Lý Phim", moviesPanel);
        
        // Tab quản lý đặt vé - ĐÃ SỬA: Loại bỏ icon
        JPanel bookingsPanel = createBookingsPanel();
        tabbedPane.addTab("Quản Lý Đặt Vé", bookingsPanel);
        
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        
        loadMovies();
        loadBookings();
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(41, 128, 185));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        panel.setPreferredSize(new Dimension(getWidth(), 80));
        
        // Title - ĐÃ SỬA: Loại bỏ icon
        JLabel titleLabel = new JLabel("MOVIE TICKET BOOKING ADMIN");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        // User info panel
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);
        
        JLabel userLabel = new JLabel("Admin: " + user.getUsername());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        userLabel.setForeground(Color.WHITE);
        
        JButton logoutButton = createHeaderButton("Đăng Xuất", new Color(231, 76, 60));
        
        userPanel.add(userLabel);
        userPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        userPanel.add(logoutButton);
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(userPanel, BorderLayout.EAST);
        
        logoutButton.addActionListener(e -> logout());
        
        return panel;
    }
    
    private JPanel createMoviesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar - ĐÃ SỬA: Loại bỏ icon
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(Color.WHITE);
        toolbar.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JButton addButton = createToolbarButton("Thêm Phim Mới", new Color(46, 204, 113));
        JButton editButton = createToolbarButton("Sửa Phim", new Color(52, 152, 219));
        JButton deleteButton = createToolbarButton("Xóa Phim", new Color(231, 76, 60));
        JButton refreshButton = createToolbarButton("Làm Mới", new Color(155, 89, 182));
        
        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);
        toolbar.add(refreshButton);
        
        // Table - ĐÃ SỬA: Loại bỏ icon
        String[] columns = {"Mã Phim", "Tên Phim", "Thể Loại", "Thời Lượng", 
                           "Suất Chiếu", "Ghế Trống", "Giá Vé (VND)"};
        movieTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 5 ? Integer.class : String.class;
            }
        };
        
        movieTable = new JTable(movieTableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                
                if (isRowSelected(row)) {
                    c.setBackground(new Color(52, 152, 219, 50));
                    c.setForeground(Color.BLACK);
                } else {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(248, 250, 252));
                    }
                    c.setForeground(Color.BLACK);
                }
                
                // Highlight low availability
                if (column == 5) {
                    int availableSeats = (Integer) getValueAt(row, column);
                    if (availableSeats < 20) {
                        c.setBackground(new Color(231, 76, 60, 30));
                    } else if (availableSeats < 50) {
                        c.setBackground(new Color(241, 196, 15, 30));
                    }
                }
                
                return c;
            }
        };
        
        // Style table
        styleTable(movieTable);
        
        JScrollPane tableScroll = new JScrollPane(movieTable);
        tableScroll.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));
        tableScroll.getViewport().setBackground(Color.WHITE);
        
        // Stats panel
        JPanel statsPanel = createStatsPanel();
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(tableScroll, BorderLayout.CENTER);
        panel.add(statsPanel, BorderLayout.SOUTH);
        
        // Event handlers
        addButton.addActionListener(e -> showAddMovieDialog());
        editButton.addActionListener(e -> showEditMovieDialog());
        deleteButton.addActionListener(e -> deleteMovie());
        refreshButton.addActionListener(e -> loadMovies());
        
        return panel;
    }
    
    private JPanel createBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Toolbar - ĐÃ SỬA: Loại bỏ icon
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(Color.WHITE);
        toolbar.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JButton refreshButton = createToolbarButton("Làm Mới", new Color(155, 89, 182));
        JButton exportButton = createToolbarButton("Xuất Báo Cáo", new Color(46, 204, 113));
        
        toolbar.add(refreshButton);
        toolbar.add(exportButton);
        
        // Table - ĐÃ SỬA: Loại bỏ icon
        String[] columns = {"Mã Vé", "Người Đặt", "Mã Phim", "Số Lượng", 
                           "Tổng Tiền (VND)", "Ngày Đặt"};
        bookingTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        bookingTable = new JTable(bookingTableModel);
        styleTable(bookingTable);
        
        JScrollPane tableScroll = new JScrollPane(bookingTable);
        tableScroll.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));
        tableScroll.getViewport().setBackground(Color.WHITE);
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(tableScroll, BorderLayout.CENTER);
        
        // Event handlers
        refreshButton.addActionListener(e -> loadBookings());
        exportButton.addActionListener(e -> exportReport());
        
        return panel;
    }
    
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        JLabel statsLabel = new JLabel("Thống kê:");
        statsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statsLabel.setForeground(new Color(41, 128, 185));
        
        JLabel totalMoviesLabel = new JLabel("Tổng phim: 0");
        totalMoviesLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        totalMoviesLabel.setForeground(new Color(52, 152, 219));
        totalMoviesLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        
        JLabel totalBookingsLabel = new JLabel("Tổng đặt vé: 0");
        totalBookingsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        totalBookingsLabel.setForeground(new Color(46, 204, 113));
        totalBookingsLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        
        JLabel revenueLabel = new JLabel("Doanh thu: 0 VND");
        revenueLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        revenueLabel.setForeground(new Color(155, 89, 182));
        revenueLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        
        panel.add(statsLabel);
        panel.add(totalMoviesLabel);
        panel.add(totalBookingsLabel);
        panel.add(revenueLabel);
        
        return panel;
    }
    
    private JButton createHeaderButton(String text, Color color) {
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
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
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
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private JButton createToolbarButton(String text, Color color) {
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
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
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
        button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(35);
        table.setSelectionBackground(new Color(52, 152, 219, 50));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(226, 232, 240));
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(1, 1));
        
        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(41, 128, 185));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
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
                    String.format("%,.0f", movie.getPrice())
                };
                movieTableModel.addRow(row);
            }
            
            updateStats();
        }
    }
    
    private void loadBookings() {
        Object result = client.sendRequest("GET_ALL_BOOKINGS", null);
        if (result instanceof List) {
            List<server.Booking> bookings = (List<server.Booking>) result;
            bookingTableModel.setRowCount(0);
            
            for (server.Booking booking : bookings) {
                Object[] row = {
                    booking.getId(),
                    booking.getUsername(),
                    booking.getMovieId(),
                    booking.getSeats(),
                    String.format("%,.0f", booking.getTotalPrice()),
                    "Hôm nay" // Có thể thêm ngày thực tế
                };
                bookingTableModel.addRow(row);
            }
        }
    }
    
    private void updateStats() {
        // Cập nhật thống kê
        int totalMovies = movieTableModel.getRowCount();
        int totalBookings = bookingTableModel.getRowCount();
        
        // Tính doanh thu
        double revenue = 0;
        for (int i = 0; i < totalBookings; i++) {
            String revenueStr = (String) bookingTableModel.getValueAt(i, 4);
            revenueStr = revenueStr.replace(",", "").replace(" VND", "");
            revenue += Double.parseDouble(revenueStr);
        }
        
        // Cập nhật labels (cần thêm logic để lấy các label từ stats panel)
    }
    
    private void showAddMovieDialog() {
        // Implementation for add movie dialog
        JOptionPane.showMessageDialog(this, "Chức năng thêm phim mới");
    }
    
    private void showEditMovieDialog() {
        // Implementation for edit movie dialog
        JOptionPane.showMessageDialog(this, "Chức năng sửa phim");
    }
    
    private void deleteMovie() {
        // Implementation for delete movie
        JOptionPane.showMessageDialog(this, "Chức năng xóa phim");
    }
    
    private void exportReport() {
        // Implementation for export report
        JOptionPane.showMessageDialog(this, "Chức năng xuất báo cáo");
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc muốn đăng xuất?", 
            "Xác nhận đăng xuất", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginGUI(client).setVisible(true);
        }
    }
}