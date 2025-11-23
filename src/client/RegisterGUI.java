package client;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RegisterGUI extends JFrame {
    private ClientApp client;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    
    public RegisterGUI(ClientApp client) {
        this.client = client;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Movie Ticket Booking");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 550);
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
        
        // Register title
        JLabel registerTitle = new JLabel("Đăng ký");
        registerTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        registerTitle.setForeground(new Color(44, 62, 80));
        registerTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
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
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Confirm password field
        confirmPasswordField = createBeautifulPasswordField("Mật khẩu");
        confirmPasswordField.setMaximumSize(new Dimension(300, 45));
        
        // Khoảng cách
        formPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Separator
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(200, 200, 200));
        separator.setMaximumSize(new Dimension(300, 1));
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Khoảng cách
        formPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Register button
        JButton registerButton = createBeautifulButton("Đăng ký", new Color(41, 128, 185));
        registerButton.setMaximumSize(new Dimension(300, 45));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        formPanel.add(usernameField);
        formPanel.add(passwordField);
        formPanel.add(confirmPasswordField);
        formPanel.add(separator);
        formPanel.add(registerButton);
        
        // Login link
        JPanel loginPanel = new JPanel();
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JLabel loginLabel = new JLabel("Đã có tài khoản? Đăng nhập");
        loginLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loginLabel.setForeground(new Color(41, 128, 185));
        loginLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        loginPanel.add(loginLabel);
        
        // Add components
        mainPanel.add(titleLabel);
        mainPanel.add(registerTitle);
        mainPanel.add(formPanel);
        mainPanel.add(loginPanel);
        
        add(mainPanel);
        
        // Event handlers
        registerButton.addActionListener(e -> register());
        loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                openLogin();
            }
        });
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
    
    private void register() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        if (username.equals("Tên đăng nhập") || password.equals("Mật khẩu") || 
            confirmPassword.equals("Mật khẩu") || username.isEmpty() || 
            password.isEmpty() || confirmPassword.isEmpty()) {
            showErrorDialog("Vui lòng nhập đầy đủ thông tin!");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            showErrorDialog("Mật khẩu xác nhận không khớp!");
            return;
        }
        
        if (password.length() < 6) {
            showErrorDialog("Mật khẩu phải có ít nhất 6 ký tự!");
            return;
        }
        
        Object result = client.sendRequest("REGISTER", new String[]{username, password});
        
        if (result instanceof Boolean && (Boolean) result) {
            JOptionPane.showMessageDialog(this, 
                "Đăng ký thành công! Vui lòng đăng nhập.", 
                "Thành công", 
                JOptionPane.INFORMATION_MESSAGE);
            openLogin();
        } else {
            showErrorDialog("Tên đăng nhập đã tồn tại!");
        }
    }
    
    private void openLogin() {
        dispose();
        new LoginGUI(client).setVisible(true);
    }
    
    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
}