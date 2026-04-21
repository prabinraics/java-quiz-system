package javafinalgui;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import javax.swing.border.CompoundBorder;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.SwingConstants;

/**
 * UserLoginPage - Login and registration interface for quiz game users.
 * Allows users to login with existing credentials or automatically register new users.
 */
public class UserLoginPage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField name;
    
    // Modern color palette
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(39, 174, 96);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_DARK = new Color(44, 62, 80);
    private final Color TEXT_LIGHT = new Color(127, 140, 141);
    private final Color ACCENT_COLOR = new Color(155, 89, 182);

    /**
     * Launch the application.
     */
//    public static void main(String[] args) {
//        EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                try {
//                    UserLoginPage frame = new UserLoginPage();
//                    frame.setVisible(true);
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//    }

    /**
     * Create the frame.
     * Initializes the login page with input fields for name and difficulty level.
     */
    public UserLoginPage() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 650);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBackground(BACKGROUND_COLOR);
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBounds(0, 0, 900, 100);
        headerPanel.setLayout(null);
        contentPane.add(headerPanel);

        JLabel titleLabel = new JLabel("User Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0, 25, 900, 50);
        headerPanel.add(titleLabel);

        // Back Button (Top Left)
        JButton btnBack = new JButton("BACK");
        btnBack.setFont(new Font("Arial", Font.BOLD, 13));
        btnBack.setForeground(Color.WHITE);
        btnBack.setBackground(DANGER_COLOR);
        btnBack.setBorder(new EmptyBorder(8, 20, 8, 20));
        btnBack.setFocusPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.setBounds(30, 30, 90, 35);
        
        btnBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnBack.setBackground(new Color(192, 57, 43));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnBack.setBackground(DANGER_COLOR);
            }
        });
        
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnBack);
                currentFrame.setVisible(false);
                Main main = new Main();
                main.setVisible(true);
            }
        });
        headerPanel.add(btnBack);

        // Login Card Panel
        JPanel loginCard = new JPanel();
        loginCard.setBackground(CARD_COLOR);
        loginCard.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 2, true),
            new EmptyBorder(40, 50, 40, 50)
        ));
        loginCard.setBounds(200, 150, 500, 400);
        loginCard.setLayout(null);
        contentPane.add(loginCard);

        // Welcome Message
        JLabel welcomeLabel = new JLabel("Welcome to Quiz Game");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(TEXT_DARK);
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setBounds(0, 20, 400, 35);
        loginCard.add(welcomeLabel);

        JLabel subLabel = new JLabel("Please enter your details to continue");
        subLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subLabel.setForeground(TEXT_LIGHT);
        subLabel.setHorizontalAlignment(SwingConstants.CENTER);
        subLabel.setBounds(0, 55, 400, 25);
        loginCard.add(subLabel);

        // Name Label
        JLabel lblName = new JLabel("Name");
        lblName.setFont(new Font("Arial", Font.BOLD, 16));
        lblName.setForeground(TEXT_DARK);
        lblName.setBounds(30, 110, 100, 25);
        loginCard.add(lblName);

        // Name Input Field
        name = new JTextField();
        name.setFont(new Font("Arial", Font.PLAIN, 15));
        name.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 2, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        name.setBounds(30, 140, 340, 45);
        name.setColumns(10);
        
        name.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                name.setBorder(new CompoundBorder(
                    new LineBorder(PRIMARY_COLOR, 2, true),
                    new EmptyBorder(8, 12, 8, 12)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                name.setBorder(new CompoundBorder(
                    new LineBorder(new Color(189, 195, 199), 2, true),
                    new EmptyBorder(8, 12, 8, 12)
                ));
            }
        });
        loginCard.add(name);

        // Difficulty Label
        JLabel lblDifficulty = new JLabel("Difficulty Level");
        lblDifficulty.setFont(new Font("Arial", Font.BOLD, 16));
        lblDifficulty.setForeground(TEXT_DARK);
        lblDifficulty.setBounds(30, 205, 150, 25);
        loginCard.add(lblDifficulty);

        // Difficulty ComboBox
        JComboBox level = new JComboBox();
        level.setFont(new Font("Arial", Font.PLAIN, 15));
        level.setModel(new DefaultComboBoxModel(new String[]{"Beginner", "Intermediate", "Advanced"}));
        level.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 2, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        level.setBackground(Color.WHITE);
        level.setCursor(new Cursor(Cursor.HAND_CURSOR));
        level.setBounds(30, 235, 340, 45);
        loginCard.add(level);

        // Proceed Button
        JButton btnProceed = new JButton("PROCEED");
        btnProceed.setFont(new Font("Arial", Font.BOLD, 18));
        btnProceed.setForeground(Color.WHITE);
        btnProceed.setBackground(SUCCESS_COLOR);
        btnProceed.setBorder(new EmptyBorder(12, 40, 12, 40));
        btnProceed.setFocusPainted(false);
        btnProceed.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnProceed.setBounds(110, 310, 180, 50);
        
        btnProceed.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnProceed.setBackground(new Color(46, 204, 113));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnProceed.setBackground(SUCCESS_COLOR);
            }
        });
        
        btnProceed.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (name.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(contentPane, "Please fill the fields", "Empty fields", JOptionPane.ERROR_MESSAGE);
                } else {
                    String username = name.getText();
                    String userlevel = level.getSelectedItem().toString();
                    UserLogin login = new UserLogin();
                    UserDashboard ud = new UserDashboard(username, userlevel);
                    if (login.login(username, userlevel)) {
                        JOptionPane.showMessageDialog(contentPane, "Login Successful");
                        JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnProceed);
                        currentFrame.setVisible(false);
                        ud.setVisible(true);
                    } else {
                        UserRegister register = new UserRegister();
                        register.signup(username, userlevel);
                        JOptionPane.showMessageDialog(contentPane, "Registration Successful");
                        JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnProceed);
                        currentFrame.setVisible(false);
                        ud.setVisible(true);
                    }
                }
            }
        });
        loginCard.add(btnProceed);

        // Info Label
        JLabel infoLabel = new JLabel("New users will be registered automatically");
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        infoLabel.setForeground(TEXT_LIGHT);
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoLabel.setBounds(0, 570, 900, 20);
        contentPane.add(infoLabel);

        // Decorative Side Panels
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(52, 152, 219, 50));
        leftPanel.setBounds(0, 100, 200, 550);
        contentPane.add(leftPanel);

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(52, 152, 219, 50));
        rightPanel.setBounds(700, 100, 200, 550);
        contentPane.add(rightPanel);
    }
}