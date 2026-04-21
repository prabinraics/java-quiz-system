package javafinalgui;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import javax.swing.border.CompoundBorder;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;

/**
 * UserDashboard - Main dashboard interface for quiz game users.
 * Provides access to play quiz, view leaderboard, check user details, and logout.
 */
public class UserDashboard extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
    // Modern color palette
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(39, 174, 96);
    private final Color WARNING_COLOR = new Color(243, 156, 18);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_DARK = new Color(44, 62, 80);
    private final Color TEXT_LIGHT = new Color(127, 140, 141);

    /**
     * Launch the application.
     */
//    public static void main(String[] args) {
//        EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                try {
//                    UserDashboard frame = new UserDashboard("Test", "Beginner");
//                    frame.setVisible(true);
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//    }

    /**
     * Create the frame.
     * Initializes the user dashboard with personalized greeting and action buttons.
     * 
     * @param name The name of the logged-in user
     * @param level The difficulty level of the user (Beginner, Intermediate, Advanced)
     */
    public UserDashboard(String name, String level) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1000, 700);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBackground(BACKGROUND_COLOR);
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBounds(0, 0, 1000, 120);
        headerPanel.setLayout(null);
        contentPane.add(headerPanel);

        JLabel titleLabel = new JLabel("Quiz Game Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 38));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0, 20, 1000, 50);
        headerPanel.add(titleLabel);

        JLabel welcomeLabel = new JLabel("Welcome, " + name + "!");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 22));
        welcomeLabel.setForeground(new Color(189, 224, 254));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setBounds(0, 70, 1000, 35);
        headerPanel.add(welcomeLabel);

        // Logout Button (Top Right)
        JButton btnLogout = new JButton("LOGOUT");
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBackground(DANGER_COLOR);
        btnLogout.setBorder(new EmptyBorder(10, 25, 10, 25));
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.setBounds(850, 25, 120, 40);
        
        btnLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogout.setBackground(new Color(192, 57, 43));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogout.setBackground(DANGER_COLOR);
            }
        });
        
        btnLogout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int response = JOptionPane.showConfirmDialog(contentPane, "Are you sure?", "Logout", JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnLogout);
                    currentFrame.setVisible(false);
                    Main main = new Main();
                    main.setVisible(true);
                }
            }
        });
        headerPanel.add(btnLogout);

        // User Info Card
        JPanel userInfoCard = new JPanel();
        userInfoCard.setBackground(CARD_COLOR);
        userInfoCard.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 2, true),
            new EmptyBorder(20, 25, 20, 25)
        ));
        userInfoCard.setBounds(50, 150, 900, 100);
        userInfoCard.setLayout(null);
        contentPane.add(userInfoCard);

        JLabel lblPlayerName = new JLabel("Player: " + name);
        lblPlayerName.setFont(new Font("Arial", Font.BOLD, 20));
        lblPlayerName.setForeground(TEXT_DARK);
        lblPlayerName.setBounds(30, 15, 400, 30);
        userInfoCard.add(lblPlayerName);

        JLabel lblLevel = new JLabel("Difficulty Level: " + level.toUpperCase());
        lblLevel.setFont(new Font("Arial", Font.PLAIN, 18));
        lblLevel.setForeground(TEXT_LIGHT);
        lblLevel.setBounds(30, 50, 400, 25);
        userInfoCard.add(lblLevel);

        JButton btnYourDetails = new JButton("VIEW YOUR DETAILS");
        btnYourDetails.setFont(new Font("Arial", Font.BOLD, 14));
        btnYourDetails.setForeground(Color.WHITE);
        btnYourDetails.setBackground(TEXT_LIGHT);
        btnYourDetails.setBorder(new EmptyBorder(10, 20, 10, 20));
        btnYourDetails.setFocusPainted(false);
        btnYourDetails.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnYourDetails.setBounds(680, 25, 200, 45);
        
        btnYourDetails.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnYourDetails.setBackground(new Color(149, 165, 166));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnYourDetails.setBackground(TEXT_LIGHT);
            }
        });
        
        btnYourDetails.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showUserDetailsDialog(name, level);
            }
        });
        userInfoCard.add(btnYourDetails);

        // Main Play Button Card
        JPanel playCard = new JPanel();
        playCard.setBackground(SUCCESS_COLOR);
        playCard.setBorder(new LineBorder(new Color(39, 174, 96), 3, true));
        playCard.setBounds(250, 280, 500, 200);
        playCard.setLayout(new BorderLayout());
        contentPane.add(playCard);

        JButton playbutton = new JButton("START QUIZ");
        playbutton.setFont(new Font("Arial", Font.BOLD, 42));
        playbutton.setForeground(Color.WHITE);
        playbutton.setBackground(SUCCESS_COLOR);
        playbutton.setBorder(new EmptyBorder(30, 50, 30, 50));
        playbutton.setFocusPainted(false);
        playbutton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        playbutton.setHorizontalAlignment(SwingConstants.CENTER);
        
        playbutton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                playbutton.setBackground(new Color(46, 204, 113));
                playCard.setBackground(new Color(46, 204, 113));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                playbutton.setBackground(SUCCESS_COLOR);
                playCard.setBackground(SUCCESS_COLOR);
            }
        });
        
        playbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(contentPane, 
                    "A total of 10 questions will be asked. If you leave in middle your progress won't be saved",
                    "Warning", JOptionPane.WARNING_MESSAGE);
                PlayGamePage pg = new PlayGamePage(name, level);
                pg.setVisible(true);
            }
        });
        playCard.add(playbutton, BorderLayout.CENTER);

        JLabel playHint = new JLabel("Click to start your quiz challenge!");
        playHint.setFont(new Font("Arial", Font.ITALIC, 14));
        playHint.setForeground(Color.WHITE);
        playHint.setHorizontalAlignment(SwingConstants.CENTER);
        playHint.setBorder(new EmptyBorder(0, 0, 15, 0));
        playCard.add(playHint, BorderLayout.SOUTH);

        // Leaderboard Button
        JButton btnShowLeaderboard = new JButton("VIEW LEADERBOARD");
        btnShowLeaderboard.setFont(new Font("Arial", Font.BOLD, 18));
        btnShowLeaderboard.setForeground(Color.WHITE);
        btnShowLeaderboard.setBackground(WARNING_COLOR);
        btnShowLeaderboard.setBorder(new EmptyBorder(15, 40, 15, 40));
        btnShowLeaderboard.setFocusPainted(false);
        btnShowLeaderboard.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnShowLeaderboard.setBounds(350, 520, 300, 60);
        
        btnShowLeaderboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnShowLeaderboard.setBackground(new Color(211, 84, 0));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnShowLeaderboard.setBackground(WARNING_COLOR);
            }
        });
        
        btnShowLeaderboard.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showLeaderBoardDialog();
            }
        });
        contentPane.add(btnShowLeaderboard);

        // Footer Label
        JLabel footerLabel = new JLabel("Good luck with your quiz!");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        footerLabel.setForeground(TEXT_LIGHT);
        footerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        footerLabel.setBounds(0, 610, 1000, 30);
        contentPane.add(footerLabel);
    }

    /**
     * Displays a dialog showing detailed information about the user.
     * Shows user ID, name, level, and scores in different categories.
     * 
     * @param name The name of the user
     * @param level The difficulty level of the user
     */
    private void showUserDetailsDialog(String name, String level) {
        JDialog dialog = new JDialog(this, "User Details - " + name, true);
        dialog.setSize(700, 300);
        dialog.getContentPane().setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(BACKGROUND_COLOR);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(700, 60));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel headerLabel = new JLabel("Your Performance Details");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerLabel.setBorder(new EmptyBorder(15, 0, 0, 0));
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        
        dialog.getContentPane().add(headerPanel, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Level");
        model.addColumn("Sports");
        model.addColumn("History");
        model.addColumn("Java");

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 15));
        table.getTableHeader().setBackground(SECONDARY_COLOR);
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane detailTable = new JScrollPane(table);
        detailTable.setBorder(new EmptyBorder(15, 15, 15, 15));

        Competitor.showuserdetails(model, name, level);

        dialog.getContentPane().add(detailTable, BorderLayout.CENTER);

        // Close Button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        JButton closeBtn = new JButton("CLOSE");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        closeBtn.setBackground(PRIMARY_COLOR);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBorder(new EmptyBorder(10, 30, 10, 30));
        closeBtn.setFocusPainted(false);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(closeBtn);
        dialog.getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    /**
     * Displays a dialog showing the leaderboard for all difficulty levels.
     * Shows top players and their scores in Sports, History, and Java categories.
     */
    private void showLeaderBoardDialog() {
        JDialog dialog = new JDialog(this, "Leaderboard - Top Players", true);
        dialog.setSize(800, 650);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(BACKGROUND_COLOR);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(WARNING_COLOR);
        headerPanel.setPreferredSize(new Dimension(800, 70));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel headerLabel = new JLabel("Global Leaderboard");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerLabel.setBorder(new EmptyBorder(18, 0, 0, 0));
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        
        dialog.add(headerPanel, BorderLayout.NORTH);

        // Create main panel with vertical layout
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Beginner Leaderboard
        JPanel beginnerPanel = createLeaderboardPanel("BEGINNER LEVEL", new Color(46, 204, 113));
        DefaultTableModel beginnerModel = new DefaultTableModel();
        beginnerModel.addColumn("Name");
        beginnerModel.addColumn("Sports");
        beginnerModel.addColumn("History");
        beginnerModel.addColumn("Java");

        JTable tableBeginner = createStyledTable(beginnerModel);
        JScrollPane scrollBeginner = new JScrollPane(tableBeginner);
        scrollBeginner.setPreferredSize(new Dimension(750, 130));

        // Intermediate Leaderboard
        JPanel intermediatePanel = createLeaderboardPanel("INTERMEDIATE LEVEL", new Color(52, 152, 219));
        DefaultTableModel intermediateModel = new DefaultTableModel();
        intermediateModel.addColumn("Name");
        intermediateModel.addColumn("Sports");
        intermediateModel.addColumn("History");
        intermediateModel.addColumn("Java");

        JTable tableIntermediate = createStyledTable(intermediateModel);
        JScrollPane scrollIntermediate = new JScrollPane(tableIntermediate);
        scrollIntermediate.setPreferredSize(new Dimension(750, 130));

        // Advanced Leaderboard
        JPanel advancedPanel = createLeaderboardPanel("ADVANCED LEVEL", new Color(155, 89, 182));
        DefaultTableModel advancedModel = new DefaultTableModel();
        advancedModel.addColumn("Name");
        advancedModel.addColumn("Sports");
        advancedModel.addColumn("History");
        advancedModel.addColumn("Java");

        JTable tableAdvanced = createStyledTable(advancedModel);
        JScrollPane scrollAdvanced = new JScrollPane(tableAdvanced);
        scrollAdvanced.setPreferredSize(new Dimension(750, 130));

        Reports.populateLeaderboard(beginnerModel, "Beginner");
        Reports.populateLeaderboard(intermediateModel, "Intermediate");
        Reports.populateLeaderboard(advancedModel, "Advanced");

        mainPanel.add(beginnerPanel);
        mainPanel.add(scrollBeginner);
        mainPanel.add(createSpacer(15));
        mainPanel.add(intermediatePanel);
        mainPanel.add(scrollIntermediate);
        mainPanel.add(createSpacer(15));
        mainPanel.add(advancedPanel);
        mainPanel.add(scrollAdvanced);

        // Make entire dialog scrollable
        JScrollPane mainScrollPane = new JScrollPane(mainPanel);
        mainScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        dialog.add(mainScrollPane, BorderLayout.CENTER);

        // Close Button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(10, 0, 15, 0));
        
        JButton closeBtn = new JButton("CLOSE");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 14));
        closeBtn.setBackground(WARNING_COLOR);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBorder(new EmptyBorder(10, 35, 10, 35));
        closeBtn.setFocusPainted(false);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(closeBtn);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    /**
     * Creates a styled panel header for leaderboard sections.
     * 
     * @param title The title text for the leaderboard section
     * @param color The background color for the header
     * @return A JPanel with styled header
     */
    private JPanel createLeaderboardPanel(String title, Color color) {
        JPanel panel = new JPanel();
        panel.setBackground(color);
        panel.setMaximumSize(new Dimension(750, 40));
        panel.setLayout(new BorderLayout());
        
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(Color.WHITE);
        label.setBorder(new EmptyBorder(8, 15, 8, 15));
        panel.add(label, BorderLayout.WEST);
        
        return panel;
    }

    /**
     * Creates a styled JTable with custom formatting.
     * 
     * @param model The DefaultTableModel for the table
     * @return A styled JTable
     */
    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(TEXT_DARK);
        table.getTableHeader().setForeground(Color.WHITE);
        return table;
    }

    /**
     * Creates a vertical spacer for layout purposes.
     * 
     * @param height The height of the spacer in pixels
     * @return A JPanel acting as a spacer
     */
    private JPanel createSpacer(int height) {
        JPanel spacer = new JPanel();
        spacer.setBackground(BACKGROUND_COLOR);
        spacer.setMaximumSize(new Dimension(750, height));
        return spacer;
    }
}