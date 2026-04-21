package javafinalgui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.border.LineBorder;
import java.awt.GridLayout;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	// Modern Color Scheme
	private static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Professional Blue
	private static final Color SUCCESS_COLOR = new Color(39, 174, 96);       // Green
	private static final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
	private static final Color DARK_BG = new Color(44, 62, 80);              // Dark Background
	private static final Color LIGHT_BG = new Color(236, 240, 241);          // Light Background
	private static final Color TEXT_COLOR = new Color(44, 62, 80);           // Dark Text
	private static final Color ACCENT_COLOR = new Color(52, 152, 219);       // Light Blue

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Main() {
		setTitle("Quiz Management System - Welcome");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 650);
		contentPane = new JPanel();
		contentPane.setBackground(LIGHT_BG);
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		// Header Panel
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(DARK_BG);
		headerPanel.setBounds(0, 0, 886, 120);
		contentPane.add(headerPanel);
		headerPanel.setLayout(null);

		JLabel lblNewLabel = new JLabel("Quiz Competition System");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 38));
		lblNewLabel.setBounds(220, 25, 500, 50);
		headerPanel.add(lblNewLabel);

		JLabel lblSubtitle = new JLabel("Competitor Management & Quiz Platform");
		lblSubtitle.setForeground(new Color(189, 195, 199));
		lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
		lblSubtitle.setBounds(265, 75, 400, 30);
		headerPanel.add(lblSubtitle);

		// Main Content Panel
		JPanel mainPanel = new JPanel();
		mainPanel.setBackground(Color.WHITE);
		mainPanel.setBorder(new LineBorder(new Color(189, 195, 199), 2, true));
		mainPanel.setBounds(150, 180, 600, 380);
		contentPane.add(mainPanel);
		mainPanel.setLayout(null);

		JLabel lblWelcome = new JLabel("Welcome!");
		lblWelcome.setForeground(TEXT_COLOR);
		lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
		lblWelcome.setBounds(220, 30, 200, 45);
		mainPanel.add(lblWelcome);

		JLabel lblChooseOption = new JLabel("Please choose an option to continue");
		lblChooseOption.setForeground(new Color(127, 140, 141));
		lblChooseOption.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblChooseOption.setBounds(165, 80, 300, 30);
		mainPanel.add(lblChooseOption);

		// User Login/Register Button
		JButton btnNewButton = new JButton("Login / Register");
		btnNewButton.setBackground(SUCCESS_COLOR);
		btnNewButton.setForeground(Color.WHITE);
		btnNewButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnNewButton.setBorder(new LineBorder(SUCCESS_COLOR, 2, true));
		btnNewButton.setFocusPainted(false);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnNewButton);
				currentFrame.setVisible(false); // Hide current frame
				UserLoginPage u=new UserLoginPage();
				u.setVisible(true);
			}
		});
		btnNewButton.setBounds(120, 150, 360, 60);
		mainPanel.add(btnNewButton);

		JLabel lblUserDesc = new JLabel("For Players - Take Quiz & Track Performance");
		lblUserDesc.setForeground(new Color(127, 140, 141));
		lblUserDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblUserDesc.setBounds(155, 215, 300, 20);
		mainPanel.add(lblUserDesc);

		// Admin Login Button
		JButton btnAdminLogin = new JButton("Admin Login");
		btnAdminLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnAdminLogin);
		        currentFrame.setVisible(false); // Hide current frame
				AdminLoginPage a=new AdminLoginPage();
				a.setVisible(true);
			}
		});
		btnAdminLogin.setBackground(PRIMARY_COLOR);
		btnAdminLogin.setForeground(Color.WHITE);
		btnAdminLogin.setFont(new Font("Segoe UI", Font.BOLD, 20));
		btnAdminLogin.setBorder(new LineBorder(PRIMARY_COLOR, 2, true));
		btnAdminLogin.setFocusPainted(false);
		btnAdminLogin.setBounds(120, 265, 360, 60);
		mainPanel.add(btnAdminLogin);

		JLabel lblAdminDesc = new JLabel("For Administrators - Manage Questions & Reports");
		lblAdminDesc.setForeground(new Color(127, 140, 141));
		lblAdminDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblAdminDesc.setBounds(140, 330, 330, 20);
		mainPanel.add(lblAdminDesc);
	}
}