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
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;

public class AdminLoginPage extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField Name;
	private JPasswordField password;
	
	// Modern Color Scheme
	private static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Professional Blue
	private static final Color SUCCESS_COLOR = new Color(39, 174, 96);       // Green
	private static final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
	private static final Color DARK_BG = new Color(44, 62, 80);              // Dark Background
	private static final Color LIGHT_BG = new Color(236, 240, 241);          // Light Background
	private static final Color TEXT_COLOR = new Color(44, 62, 80);           // Dark Text
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminLoginPage frame = new AdminLoginPage();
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
	public AdminLoginPage() {
		setTitle("Admin Login - Quiz Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 850, 600);
		contentPane = new JPanel();
		contentPane.setBackground(LIGHT_BG);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// Left Panel - Decorative
		JPanel leftPanel = new JPanel();
		leftPanel.setBackground(DARK_BG);
		leftPanel.setBounds(0, 0, 350, 563);
		contentPane.add(leftPanel);
		leftPanel.setLayout(null);
		
		JLabel lblWelcome = new JLabel("Welcome");
		lblWelcome.setForeground(Color.WHITE);
		lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 36));
		lblWelcome.setBounds(90, 150, 200, 50);
		leftPanel.add(lblWelcome);
		
		JLabel lblAdmin = new JLabel("Admin");
		lblAdmin.setForeground(PRIMARY_COLOR);
		lblAdmin.setFont(new Font("Segoe UI", Font.BOLD, 42));
		lblAdmin.setBounds(90, 200, 200, 60);
		leftPanel.add(lblAdmin);
		
		JLabel lblSubtitle = new JLabel("Quiz Management System");
		lblSubtitle.setForeground(new Color(189, 195, 199));
		lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
		lblSubtitle.setBounds(70, 270, 250, 30);
		leftPanel.add(lblSubtitle);
		
		// Right Panel - Login Form
		JPanel rightPanel = new JPanel();
		rightPanel.setBackground(Color.WHITE);
		rightPanel.setBounds(350, 0, 486, 563);
		contentPane.add(rightPanel);
		rightPanel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Admin Login");
		lblNewLabel.setForeground(TEXT_COLOR);
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
		lblNewLabel.setBounds(130, 80, 250, 50);
		rightPanel.add(lblNewLabel);
		
		JLabel lblSubheading = new JLabel("Please enter your credentials");
		lblSubheading.setForeground(new Color(127, 140, 141));
		lblSubheading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblSubheading.setBounds(130, 130, 250, 25);
		rightPanel.add(lblSubheading);
		
		JLabel lblNewLabel_1 = new JLabel("Username");
		lblNewLabel_1.setForeground(TEXT_COLOR);
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblNewLabel_1.setBounds(80, 200, 120, 25);
		rightPanel.add(lblNewLabel_1);
		
		Name = new JTextField();
		Name.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		Name.setBorder(new LineBorder(new Color(189, 195, 199), 2, true));
		Name.setBounds(80, 235, 320, 40);
		rightPanel.add(Name);
		Name.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Password");
		lblNewLabel_1_1.setForeground(TEXT_COLOR);
		lblNewLabel_1_1.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblNewLabel_1_1.setBounds(80, 300, 120, 25);
		rightPanel.add(lblNewLabel_1_1);
		
		password = new JPasswordField();
		password.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		password.setBorder(new LineBorder(new Color(189, 195, 199), 2, true));
		password.setBounds(80, 335, 320, 40);
		rightPanel.add(password);
		
		JButton Login = new JButton("Login");
		Login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(Name.getText().isEmpty() || new String(password.getPassword()).isEmpty()) {
					JOptionPane.showMessageDialog(contentPane, "Please fill the fields","Empty fields",JOptionPane.ERROR_MESSAGE);
				}
				else {
					String name=Name.getText();
					String pass = new String(password.getPassword());//getpassword returns char array so converting to String
					AdminLogin a=new AdminLogin();
					if(a.login(name, pass)) {
						JOptionPane.showMessageDialog(contentPane, "Login Successful","Success",JOptionPane.INFORMATION_MESSAGE);//contentPane parameters centers dialog box w.r.t the contentPane
						JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(Login);
						currentFrame.setVisible(false); // Hide current frame
						AdminDashboard ad=new AdminDashboard();
						ad.setVisible(true);
					}
					else {
						JOptionPane.showMessageDialog(contentPane, "Invalid Details","Error",JOptionPane.ERROR_MESSAGE);
					}					
				}
			}
		});
		Login.setForeground(Color.WHITE);
		Login.setFont(new Font("Segoe UI", Font.BOLD, 16));
		Login.setBackground(SUCCESS_COLOR);
		Login.setBorder(new LineBorder(SUCCESS_COLOR, 2, true));
		Login.setFocusPainted(false);
		Login.setBounds(80, 410, 320, 45);
		rightPanel.add(Login);
		
		JButton BackButton = new JButton("Back");
		BackButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(BackButton);
		        currentFrame.setVisible(false); // Hide current frame
		        Main main=new Main();
		        main.setVisible(true);
			}
		});
		BackButton.setForeground(Color.WHITE);
		BackButton.setBackground(DANGER_COLOR);
		BackButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
		BackButton.setBorder(new LineBorder(DANGER_COLOR, 2, true));
		BackButton.setFocusPainted(false);
		BackButton.setBounds(80, 475, 150, 40);
		rightPanel.add(BackButton);
	}
}