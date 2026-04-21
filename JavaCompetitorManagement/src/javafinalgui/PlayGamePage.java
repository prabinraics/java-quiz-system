package javafinalgui;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.SwingConstants;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.border.LineBorder;
import javax.swing.border.CompoundBorder;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.border.MatteBorder;

/**
 * PlayGamePage - Quiz game interface for displaying questions and collecting user answers.
 * This class creates a modern GUI for the quiz game with progress tracking and scoring.
 */
public class PlayGamePage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JLabel questionlabel;
    private JRadioButton o1, o2, o3, o4;
    private JButton submitbutton;
    
    private ArrayList<Integer> questionIDs;
    private int currentQuestionIndex = 0;
    private int currentQuestionID;
    private int correct = 0;
    private int hscore = 0;
    private int sscore = 0;
    private int jscore = 0;
    private String pname, plevel;
    private JLabel progressLabel;
    private JLabel scoreLabel;
    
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
     * Create the frame.
     * Initializes the quiz game interface with questions for the specified difficulty level.
     * 
     * @param name The name of the player
     * @param level The difficulty level (easy, medium, hard)
     */
    public PlayGamePage(String name, String level) {
        pname = name;
        plevel = level;
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 950, 780);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setBackground(BACKGROUND_COLOR);
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Top Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBounds(0, 0, 950, 90);
        headerPanel.setLayout(null);
        contentPane.add(headerPanel);

        JLabel titleLabel = new JLabel("Quiz Challenge");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBounds(0, 15, 950, 45);
        headerPanel.add(titleLabel);

        JLabel welcomeLabel = new JLabel("Welcome, " + pname + "!");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        welcomeLabel.setForeground(new Color(189, 224, 254));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setBounds(0, 60, 950, 25);
        headerPanel.add(welcomeLabel);

        // Info Panel (Progress & Score)
        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(CARD_COLOR);
        infoPanel.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 2, false),
            new EmptyBorder(15, 20, 15, 20)
        ));
        infoPanel.setBounds(40, 110, 870, 70);
        infoPanel.setLayout(null);
        contentPane.add(infoPanel);

        progressLabel = new JLabel("Question 1 of 5");
        progressLabel.setFont(new Font("Arial", Font.BOLD, 18));
        progressLabel.setForeground(TEXT_DARK);
        progressLabel.setBounds(20, 5, 350, 30);
        infoPanel.add(progressLabel);

        JLabel levelLabel = new JLabel("Difficulty: " + level.toUpperCase());
        levelLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        levelLabel.setForeground(TEXT_LIGHT);
        levelLabel.setBounds(20, 35, 350, 25);
        infoPanel.add(levelLabel);

        scoreLabel = new JLabel("Score: 0/5");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        scoreLabel.setForeground(SUCCESS_COLOR);
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        scoreLabel.setBounds(500, 20, 350, 30);
        infoPanel.add(scoreLabel);

        // Question Card Panel
        JPanel questionCard = new JPanel();
        questionCard.setBackground(CARD_COLOR);
        questionCard.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 2, false),
            new EmptyBorder(25, 30, 25, 30)
        ));
        questionCard.setBounds(40, 200, 870, 160);
        questionCard.setLayout(new BorderLayout());
        contentPane.add(questionCard);

        JLabel questionHeader = new JLabel("QUESTION");
        questionHeader.setFont(new Font("Arial", Font.BOLD, 14));
        questionHeader.setForeground(PRIMARY_COLOR);
        questionCard.add(questionHeader, BorderLayout.NORTH);

        questionlabel = new JLabel("<html>Question will appear here...</html>");
        questionlabel.setFont(new Font("Arial", Font.PLAIN, 17));
        questionlabel.setForeground(TEXT_DARK);
        questionlabel.setVerticalAlignment(SwingConstants.TOP);
        questionlabel.setBorder(new EmptyBorder(10, 0, 0, 0));
        questionCard.add(questionlabel, BorderLayout.CENTER);

        // Options Panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setBackground(BACKGROUND_COLOR);
        optionsPanel.setBounds(40, 380, 870, 270);
        optionsPanel.setLayout(null);
        contentPane.add(optionsPanel);

        JLabel optionsHeader = new JLabel("SELECT YOUR ANSWER");
        optionsHeader.setFont(new Font("Arial", Font.BOLD, 13));
        optionsHeader.setForeground(TEXT_LIGHT);
        optionsHeader.setBounds(0, 0, 870, 20);
        optionsPanel.add(optionsHeader);

        o1 = createStyledRadioButton("Option 1", 30);
        o2 = createStyledRadioButton("Option 2", 90);
        o3 = createStyledRadioButton("Option 3", 150);
        o4 = createStyledRadioButton("Option 4", 210);

        optionsPanel.add(o1);
        optionsPanel.add(o2);
        optionsPanel.add(o3);
        optionsPanel.add(o4);

        ButtonGroup g = new ButtonGroup();
        g.add(o1);
        g.add(o2);
        g.add(o3);
        g.add(o4);

        // Submit Button
        submitbutton = new JButton("SUBMIT ANSWER");
        submitbutton.setFont(new Font("Arial", Font.BOLD, 16));
        submitbutton.setForeground(Color.WHITE);
        submitbutton.setBackground(SUCCESS_COLOR);
        submitbutton.setBorder(new EmptyBorder(15, 50, 15, 50));
        submitbutton.setFocusPainted(false);
        submitbutton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitbutton.setBounds(370, 670, 210, 55);
        
        submitbutton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                submitbutton.setBackground(new Color(46, 204, 113));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                submitbutton.setBackground(SUCCESS_COLOR);
            }
        });
        
        submitbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String buttonText = o1.isSelected() ? o1.getText() :
                                   o2.isSelected() ? o2.getText() :
                                   o3.isSelected() ? o3.getText() :
                                   o4.isSelected() ? o4.getText() : null;
                
                if (buttonText == null) {
                    JOptionPane.showMessageDialog(contentPane, "Please select an answer before submitting!", 
                                                "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    if (QuizGame.checkans(questionIDs.get(currentQuestionIndex), buttonText)) {
                        correct++;
                        String category = Questions.getcat(questionIDs.get(currentQuestionIndex));
                        if (category.equals("History")) {
                            hscore++;
                        } else if (category.equals("Sports")) {
                            sscore++;
                        } else {
                            jscore++;
                        }
                        JOptionPane.showMessageDialog(contentPane, "Correct Answer!", 
                                                    "Correct", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(contentPane, "Incorrect Answer", 
                                                    "Incorrect", JOptionPane.ERROR_MESSAGE);
                    }
                    
                    updateScore();
                    nextQuestion();
                }
            }
        });
        contentPane.add(submitbutton);

        questionIDs = QuizGame.getrandomfiveids(level);
        if (!questionIDs.isEmpty()) {
            loadQuestion(0);
        } else {
            JOptionPane.showMessageDialog(this, "No questions available for this level!", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

    /**
     * Creates a styled radio button with hover effects and custom borders.
     * 
     * @param text The text to display on the radio button
     * @param yOffset The vertical position offset for the button
     * @return A customized JRadioButton with modern styling
     */
    private JRadioButton createStyledRadioButton(String text, int yOffset) {
        JRadioButton rb = new JRadioButton(text);
        rb.setFont(new Font("Arial", Font.PLAIN, 15));
        rb.setForeground(TEXT_DARK);
        rb.setBackground(CARD_COLOR);
        rb.setBorder(new CompoundBorder(
            new LineBorder(new Color(189, 195, 199), 2, true),
            new EmptyBorder(12, 18, 12, 18)
        ));
        rb.setBounds(0, yOffset, 870, 50);
        rb.setCursor(new Cursor(Cursor.HAND_CURSOR));
        rb.setFocusPainted(false);
        
        rb.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (!rb.isSelected()) {
                    rb.setBackground(new Color(236, 240, 241));
                    rb.setBorder(new CompoundBorder(
                        new LineBorder(PRIMARY_COLOR, 2, true),
                        new EmptyBorder(12, 18, 12, 18)
                    ));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (!rb.isSelected()) {
                    rb.setBackground(CARD_COLOR);
                    rb.setBorder(new CompoundBorder(
                        new LineBorder(new Color(189, 195, 199), 2, true),
                        new EmptyBorder(12, 18, 12, 18)
                    ));
                }
            }
        });
        
        rb.addActionListener(e -> {
            rb.setBackground(new Color(235, 245, 251));
            rb.setBorder(new CompoundBorder(
                new LineBorder(PRIMARY_COLOR, 3, true),
                new EmptyBorder(12, 18, 12, 18)
            ));
        });
        
        return rb;
    }

    /**
     * Loads a question at the specified index from the question list.
     * Updates the UI with the question text and shuffled answer options.
     * 
     * @param index The index of the question to load
     */
    private void loadQuestion(int index) {
        if (index < questionIDs.size()) {
            currentQuestionIndex = index;
            currentQuestionID = questionIDs.get(index);

            ArrayList<String> options = QuizGame.getshuffledoptions(currentQuestionID);
            String questionText = Questions.getqn(currentQuestionID);

            if (options != null && options.size() == 4) {
                questionlabel.setText("<html>" + questionText + "</html>");
                o1.setText(options.get(0));
                o2.setText(options.get(1));
                o3.setText(options.get(2));
                o4.setText(options.get(3));
                
                // Reset button styles
                for (JRadioButton rb : new JRadioButton[]{o1, o2, o3, o4}) {
                    rb.setSelected(false);
                    rb.setBackground(CARD_COLOR);
                    rb.setBorder(new CompoundBorder(
                        new LineBorder(new Color(189, 195, 199), 2, true),
                        new EmptyBorder(12, 18, 12, 18)
                    ));
                }
                
                progressLabel.setText("Question " + (index + 1) + " of " + questionIDs.size());
            } else {
                JOptionPane.showMessageDialog(this, "Error loading question!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Moves to the next question in the quiz.
     * If all questions are completed, saves scores and displays the final report.
     */
    private void nextQuestion() {
        if (currentQuestionIndex + 1 < questionIDs.size()) {
            loadQuestion(currentQuestionIndex + 1);
        } else {
            Reports.addscores(pname, plevel, hscore, sscore, jscore);
            JOptionPane.showMessageDialog(this, "Quiz Completed!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            createReportDialog();
        }
    }

    /**
     * Updates the score display label with the current score.
     */
    private void updateScore() {
        scoreLabel.setText("Score: " + correct + "/" + questionIDs.size());
    }

    /**
     * Creates and displays a dialog showing the quiz results report.
     * Displays player name, level, date, correct answers, and final score.
     */
    private void createReportDialog() {
        JDialog dialog = new JDialog(this, "Quiz Report - " + pname, true);
        dialog.setSize(700, 550);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(BACKGROUND_COLOR);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(700, 100));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel headerLabel = new JLabel("Quiz Results");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 32));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerLabel.setBorder(new EmptyBorder(30, 0, 0, 0));
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        
        dialog.add(headerPanel, BorderLayout.NORTH);

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(CARD_COLOR);
        contentPanel.setBorder(new EmptyBorder(45, 60, 45, 60));
        contentPanel.setLayout(new GridLayout(5, 1, 0, 20));

        JLabel lblName = new JLabel();
        JLabel lblLevel = new JLabel();
        JLabel lblDate = new JLabel();
        JLabel lblCorrect = new JLabel();
        JLabel lblScore = new JLabel();

        for (JLabel lbl : new JLabel[]{lblName, lblLevel, lblDate, lblCorrect, lblScore}) {
            lbl.setFont(new Font("Arial", Font.PLAIN, 19));
            lbl.setForeground(TEXT_DARK);
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
        }

        LocalDateTime myDateObj = LocalDateTime.now();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate = myDateObj.format(myFormatObj);

        Reports.generatereport(lblName, lblLevel, lblDate, lblCorrect, lblScore, formattedDate, pname, plevel, correct);

        contentPanel.add(lblName);
        contentPanel.add(lblLevel);
        contentPanel.add(lblDate);
        contentPanel.add(lblCorrect);
        contentPanel.add(lblScore);

        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setBackground(BACKGROUND_COLOR);
        wrapperPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        wrapperPanel.add(contentPanel, BorderLayout.CENTER);

        dialog.add(wrapperPanel, BorderLayout.CENTER);

        // Close Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        JButton closeBtn = new JButton("CLOSE");
        closeBtn.setFont(new Font("Arial", Font.BOLD, 16));
        closeBtn.setBackground(PRIMARY_COLOR);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBorder(new EmptyBorder(14, 50, 14, 50));
        closeBtn.setFocusPainted(false);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> dialog.dispose());
        
        closeBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeBtn.setBackground(SECONDARY_COLOR);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeBtn.setBackground(PRIMARY_COLOR);
            }
        });
        
        buttonPanel.add(closeBtn);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(contentPane);
        dialog.setVisible(true);
    }
}