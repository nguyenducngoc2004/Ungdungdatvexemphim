package client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class LoginGUI extends JFrame {
    private ClientApp client;
    private JTextField usernameField;
    private JPasswordField passwordField;
    
    public LoginGUI(ClientApp client) {
        this.client = client;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Movie Ticket Booking");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
        
        // Main panel với layout đẹp
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        
        // Title
        JLabel titleLabel = new JLabel("Movie Ticket Booking");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(new Color(41, 128, 185));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Login title
        JLabel loginTitle = new JLabel("Đăng nhập");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        loginTitle.setForeground(new Color(44, 62, 80));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Username field
        usernameField = createBeautifulTextField("Tên đăng nhập");
        usernameField.setMaximumSize(new Dimension(300, 45));
        
        // Khoảng cách
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Password field
        passwordField = createBeautifulPasswordField("Mật khẩu");
        passwordField.setMaximumSize(new Dimension(300, 45));
        
        // Khoảng cách
        formPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Separator
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(200, 200, 200));
        separator.setMaximumSize(new Dimension(300, 1));
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Khoảng cách
        formPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Login button
        JButton loginButton = createBeautifulButton("Đăng nhập", new Color(41, 128, 185));
        loginButton.setMaximumSize(new Dimension(300, 45));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        formPanel.add(usernameField);
        formPanel.add(passwordField);
        formPanel.add(separator);
        formPanel.add(loginButton);
        
        // Register link
        JPanel registerPanel = new JPanel();
        registerPanel.setBackground(Color.WHITE);
        registerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JLabel registerLabel = new JLabel("Chưa có tài khoản? Đăng ký");
        registerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        registerLabel.setForeground(new Color(41, 128, 185));
        registerLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        registerPanel.add(registerLabel);
        
        // Add components
        mainPanel.add(titleLabel);
        mainPanel.add(loginTitle);
        mainPanel.add(formPanel);
        mainPanel.add(registerPanel);
        
        add(mainPanel);
        
        // Event handlers
        loginButton.addActionListener(e -> login());
        registerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                openRegister();
            }
        });
        
        // Enter key to login
        passwordField.addActionListener(e -> login());
    }
    
    private JTextField createBeautifulTextField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                if (!isOpaque() && getBorder() instanceof RoundedBorder) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(getBackground());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                }
                super.paintComponent(g);
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new RoundedBorder(15));
        field.setOpaque(false);
        field.setBackground(new Color(245, 245, 245));
        field.setForeground(Color.GRAY);
        field.setText(placeholder);
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
                field.setBackground(new Color(255, 255, 255));
                field.setBorder(new RoundedBorder(15, new Color(41, 128, 185)));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
                field.setBackground(new Color(245, 245, 245));
                field.setBorder(new RoundedBorder(15));
            }
        });
        
        return field;
    }
    
    private JPasswordField createBeautifulPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                if (!isOpaque() && getBorder() instanceof RoundedBorder) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(getBackground());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                }
                super.paintComponent(g);
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new RoundedBorder(15));
        field.setOpaque(false);
        field.setBackground(new Color(245, 245, 245));
        field.setForeground(Color.GRAY);
        field.setEchoChar((char) 0);
        field.setText(placeholder);
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•');
                }
                field.setBackground(new Color(255, 255, 255));
                field.setBorder(new RoundedBorder(15, new Color(41, 128, 185)));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setEchoChar((char) 0);
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
                field.setBackground(new Color(245, 245, 245));
                field.setBorder(new RoundedBorder(15));
            }
        });
        
        return field;
    }
    
    private JButton createBeautifulButton(String text, Color color) {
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
        
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.equals("Tên đăng nhập") || password.equals("Mật khẩu") || 
            username.isEmpty() || password.isEmpty()) {
            showErrorDialog("Vui lòng nhập đầy đủ thông tin!");
            return;
        }
        
        // Show loading
        showLoadingDialog("Đang đăng nhập...");
        
        new Thread(() -> {
            try {
                Object result = client.sendRequest("LOGIN", new String[]{username, password});
                
                SwingUtilities.invokeLater(() -> {
                    if (result instanceof server.User) {
                        server.User user = (server.User) result;
                        dispose();
                        
                        if (user.isAdmin()) {
                            new AdminGUI(client, user).setVisible(true);
                        } else {
                            new UserGUI(client, user).setVisible(true);
                        }
                    } else {
                        showErrorDialog("Tên đăng nhập hoặc mật khẩu không đúng!");
                    }
                });
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    showErrorDialog("Lỗi kết nối đến server!");
                });
            }
        }).start();
    }
    
    private void openRegister() {
        dispose();
        new RegisterGUI(client).setVisible(true);
    }
    
    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    
    private void showLoadingDialog(String message) {
        // Implementation for loading dialog
    }
}

// Custom border với bo tròn
class RoundedBorder implements javax.swing.border.Border {
    private int radius;
    private Color color;
    
    RoundedBorder(int radius) {
        this(radius, Color.GRAY);
    }
    
    RoundedBorder(int radius, Color color) {
        this.radius = radius;
        this.color = color;
    }
    
    public Insets getBorderInsets(Component c) {
        return new Insets(this.radius+1, this.radius+1, this.radius+1, this.radius+1);
    }
    
    public boolean isBorderOpaque() {
        return true;
    }
    
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.drawRoundRect(x, y, width-1, height-1, radius, radius);
    }
}