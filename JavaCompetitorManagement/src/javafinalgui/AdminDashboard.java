package javafinalgui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class AdminDashboard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private DefaultTableModel model;
	
	// Modern Color Scheme
	private static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Professional Blue
	private static final Color SUCCESS_COLOR = new Color(39, 174, 96);       // Green
	private static final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
	private static final Color WARNING_COLOR = new Color(243, 156, 18);      // Orange
	private static final Color INFO_COLOR = new Color(52, 152, 219);         // Light Blue
	private static final Color DARK_BG = new Color(44, 62, 80);              // Dark Background
	private static final Color LIGHT_BG = new Color(236, 240, 241);          // Light Background
	private static final Color TEXT_COLOR = new Color(44, 62, 80);           // Dark Text
	private static final Color HOVER_COLOR = new Color(52, 73, 94);          // Hover Effect

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					AdminDashboard frame = new AdminDashboard();
//					frame.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the frame.
	 */
	public AdminDashboard() {
		setTitle("Quiz Management System - Admin Panel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 950, 700);
		contentPane = new JPanel();
		contentPane.setBackground(LIGHT_BG);
		contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// Header Panel
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(DARK_BG);
		headerPanel.setBounds(0, 0, 936, 80);
		contentPane.add(headerPanel);
		headerPanel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Admin Dashboard");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblNewLabel.setBounds(30, 20, 300, 40);
		headerPanel.add(lblNewLabel);
		
		JLabel lblSubtitle = new JLabel("Manage Quiz Questions & View Reports");
		lblSubtitle.setForeground(new Color(189, 195, 199));
		lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblSubtitle.setBounds(30, 50, 350, 20);
		headerPanel.add(lblSubtitle);
		
		JButton Logout = new JButton("Logout");
		Logout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int response=JOptionPane.showConfirmDialog(contentPane, "Are you sure you want to logout?","Confirm Logout",JOptionPane.YES_NO_OPTION);
				if(response==JOptionPane.YES_OPTION) {
					JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(Logout);
					currentFrame.setVisible(false);
					Main main=new Main();
					main.setVisible(true);					
				}
			}
		});
		Logout.setBackground(DANGER_COLOR);
		Logout.setForeground(Color.WHITE);
		Logout.setFont(new Font("Segoe UI", Font.BOLD, 14));
		Logout.setBounds(780, 20, 120, 40);
		Logout.setFocusPainted(false);
		Logout.setBorder(new LineBorder(DANGER_COLOR, 2, true));
		headerPanel.add(Logout);
		
		// Left Panel - Questions Table
		JPanel leftPanel = new JPanel();
		leftPanel.setBackground(Color.WHITE);
		leftPanel.setBorder(new TitledBorder(new LineBorder(PRIMARY_COLOR, 2), 
			"Questions Database", TitledBorder.LEADING, TitledBorder.TOP, 
			new Font("Segoe UI", Font.BOLD, 14), PRIMARY_COLOR));
		leftPanel.setBounds(20, 100, 560, 530);
		contentPane.add(leftPanel);
		leftPanel.setLayout(null);
		
		JLabel lblSelectLevel = new JLabel("Select Level:");
		lblSelectLevel.setFont(new Font("Segoe UI", Font.BOLD, 13));
		lblSelectLevel.setForeground(TEXT_COLOR);
		lblSelectLevel.setBounds(20, 30, 100, 25);
		leftPanel.add(lblSelectLevel);
		
		JComboBox showlevelbox = new JComboBox();
		showlevelbox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		showlevelbox.setBackground(Color.WHITE);
		showlevelbox.setModel(new DefaultComboBoxModel(new String[] {"Beginner", "Intermediate", "Advanced"}));
		showlevelbox.setBounds(120, 30, 150, 30);
		leftPanel.add(showlevelbox);
		
		JButton btnShowQuestions = new JButton("Show Questions");
		btnShowQuestions.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String level=showlevelbox.getSelectedItem().toString();
				Questions.viewbylevel(model, level);
			}
		});
		btnShowQuestions.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnShowQuestions.setBackground(INFO_COLOR);
		btnShowQuestions.setForeground(Color.WHITE);
		btnShowQuestions.setBounds(290, 30, 160, 30);
		btnShowQuestions.setFocusPainted(false);
		btnShowQuestions.setBorder(new LineBorder(INFO_COLOR, 1, true));
		leftPanel.add(btnShowQuestions);
		
		JScrollPane Detailstable = new JScrollPane();
		Detailstable.setBounds(20, 80, 520, 430);
		Detailstable.setBorder(new LineBorder(new Color(189, 195, 199), 1));
		leftPanel.add(Detailstable);
		
		table = new JTable();
		table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		table.setRowHeight(25);
		table.setGridColor(new Color(189, 195, 199));
		table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		table.getTableHeader().setBackground(PRIMARY_COLOR);
		table.getTableHeader().setForeground(Color.WHITE);
		model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Category");
		model.addColumn("Question");
		model.addColumn("Answer");
		table.setModel(model);
		Detailstable.setViewportView(table);
		
		// Right Panel - Control Buttons
		JPanel rightPanel = new JPanel();
		rightPanel.setBackground(Color.WHITE);
		rightPanel.setBorder(new TitledBorder(new LineBorder(PRIMARY_COLOR, 2), 
			"Question Management", TitledBorder.LEADING, TitledBorder.TOP, 
			new Font("Segoe UI", Font.BOLD, 14), PRIMARY_COLOR));
		rightPanel.setBounds(600, 100, 310, 360);
		contentPane.add(rightPanel);
		rightPanel.setLayout(null);
		
		JLabel lblManageQuestions = new JLabel("Manage Questions:");
		lblManageQuestions.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblManageQuestions.setForeground(TEXT_COLOR);
		lblManageQuestions.setBounds(20, 30, 200, 25);
		rightPanel.add(lblManageQuestions);
		
		JButton btnAddQuestions = new JButton("Add Questions");
		btnAddQuestions.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showAddQuestionDialog();
				String level=showlevelbox.getSelectedItem().toString();
				Questions.viewbylevel(model, level);
			}
		});
		btnAddQuestions.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnAddQuestions.setBackground(SUCCESS_COLOR);
		btnAddQuestions.setForeground(Color.WHITE);
		btnAddQuestions.setBounds(20, 70, 270, 45);
		btnAddQuestions.setFocusPainted(false);
		btnAddQuestions.setBorder(new LineBorder(SUCCESS_COLOR, 2, true));
		rightPanel.add(btnAddQuestions);
		
		JButton btnUpdateQuestions = new JButton("Update Questions");
		btnUpdateQuestions.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showUpdateQuestionDialog();
				String level=showlevelbox.getSelectedItem().toString();
				Questions.viewbylevel(model, level);
			}
		});
		btnUpdateQuestions.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnUpdateQuestions.setBackground(WARNING_COLOR);
		btnUpdateQuestions.setForeground(Color.WHITE);
		btnUpdateQuestions.setBounds(20, 135, 270, 45);
		btnUpdateQuestions.setFocusPainted(false);
		btnUpdateQuestions.setBorder(new LineBorder(WARNING_COLOR, 2, true));
		rightPanel.add(btnUpdateQuestions);
		
		JButton btnDeleteQuestions = new JButton("Delete Questions");
		btnDeleteQuestions.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showDeleteQuestionDialog();
				String level=showlevelbox.getSelectedItem().toString();
				Questions.viewbylevel(model, level);
			}
		});
		btnDeleteQuestions.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnDeleteQuestions.setBackground(DANGER_COLOR);
		btnDeleteQuestions.setForeground(Color.WHITE);
		btnDeleteQuestions.setBounds(20, 200, 270, 45);
		btnDeleteQuestions.setFocusPainted(false);
		btnDeleteQuestions.setBorder(new LineBorder(DANGER_COLOR, 2, true));
		rightPanel.add(btnDeleteQuestions);
		
		// Bottom Right Panel - Reports
		JPanel reportsPanel = new JPanel();
		reportsPanel.setBackground(Color.WHITE);
		reportsPanel.setBorder(new TitledBorder(new LineBorder(PRIMARY_COLOR, 2), 
			"Reports & Statistics", TitledBorder.LEADING, TitledBorder.TOP, 
			new Font("Segoe UI", Font.BOLD, 14), PRIMARY_COLOR));
		reportsPanel.setBounds(600, 480, 310, 150);
		contentPane.add(reportsPanel);
		reportsPanel.setLayout(null);
		
		JLabel lblReports = new JLabel("View Reports:");
		lblReports.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblReports.setForeground(TEXT_COLOR);
		lblReports.setBounds(20, 30, 200, 25);
		reportsPanel.add(lblReports);
		
		JButton btnShowPlayerReports = new JButton("Player Reports");
		btnShowPlayerReports.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showUserReportsDialog();
			}
		});
		btnShowPlayerReports.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnShowPlayerReports.setBackground(new Color(155, 89, 182));
		btnShowPlayerReports.setForeground(Color.WHITE);
		btnShowPlayerReports.setBounds(20, 65, 270, 40);
		btnShowPlayerReports.setFocusPainted(false);
		btnShowPlayerReports.setBorder(new LineBorder(new Color(155, 89, 182), 2, true));
		reportsPanel.add(btnShowPlayerReports);
		
		JButton btnShowQuizStats = new JButton("Quiz Statistics");
		btnShowQuizStats.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createReportDialog();
			}
		});
		btnShowQuizStats.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnShowQuizStats.setBackground(new Color(46, 204, 113));
		btnShowQuizStats.setForeground(Color.WHITE);
		btnShowQuizStats.setBounds(20, 65, 270, 40);
		btnShowQuizStats.setFocusPainted(false);
		btnShowQuizStats.setBorder(new LineBorder(new Color(46, 204, 113), 2, true));
		// Position it below player reports
		btnShowQuizStats.setBounds(20, 65, 130, 40);
		btnShowPlayerReports.setBounds(160, 65, 130, 40);
		reportsPanel.add(btnShowQuizStats);
	}
	
	 // Method to Show Add Question Popup
    private void showAddQuestionDialog() {
        JDialog dialog = new JDialog(this, "Add New Question", true);
        dialog.setSize(500, 420);
        dialog.getContentPane().setBackground(LIGHT_BG);
        dialog.getContentPane().setLayout(new GridLayout(8, 2, 10, 10));
        
        // Add padding
        ((JPanel)dialog.getContentPane()).setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblLevel = new JLabel("Difficulty Level:");
        lblLevel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        String[] levels = {"Beginner", "Intermediate", "Advanced"};
        JComboBox<String> cmbLevel = new JComboBox<>(levels);
        cmbLevel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(new Font("Segoe UI", Font.BOLD, 13));
        String[] categories = {"Sports", "History", "Java"};
        JComboBox<String> category = new JComboBox<>(categories);
        category.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JLabel lblQuestion = new JLabel("Question:");
        lblQuestion.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtQuestion = new JTextField();
        txtQuestion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblOption1 = new JLabel("Option 1:");
        lblOption1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtOption1 = new JTextField();
        txtOption1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblOption2 = new JLabel("Option 2:");
        lblOption2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtOption2 = new JTextField();
        txtOption2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblOption3 = new JLabel("Option 3:");
        lblOption3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtOption3 = new JTextField();
        txtOption3.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblRight = new JLabel("Correct Answer:");
        lblRight.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtRight = new JTextField();
        txtRight.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnSave = new JButton("Save Question");
        btnSave.setBackground(SUCCESS_COLOR);
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	if(txtQuestion.getText().isEmpty()||txtOption1.getText().isEmpty()||txtOption2.getText().isEmpty()||txtOption2.getText().isEmpty()||txtOption3.getText().isEmpty()||txtRight.getText().isEmpty()) {
            		JOptionPane.showMessageDialog(dialog, "Please fill all the fields","Empty Fields",JOptionPane.ERROR_MESSAGE);
            	}
            	else {
            		String level = cmbLevel.getSelectedItem().toString();
            		String question = txtQuestion.getText();
            		String option1 = txtOption1.getText();
            		String option2 = txtOption2.getText();
            		String option3 = txtOption3.getText();
            		String right = txtRight.getText();
            		String cat=category.getSelectedItem().toString();
            		if(Questions.addquestions(level, cat, question, option1, option2, option3, right)) {
            			JOptionPane.showMessageDialog(dialog, "Question added successfully!","Success",JOptionPane.INFORMATION_MESSAGE);
            			dialog.dispose();
            		}
            		else {
            			JOptionPane.showMessageDialog(dialog, "Error occurred. Please try again.","Error",JOptionPane.ERROR_MESSAGE);
            		}
            	}
            }
        });
        
        JButton btnCancel = new JButton("Cancel");
        btnCancel.setBackground(DANGER_COLOR);
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(e -> dialog.dispose());

        dialog.getContentPane().add(lblLevel);
        dialog.getContentPane().add(cmbLevel);
        dialog.getContentPane().add(lblCategory);
        dialog.getContentPane().add(category);
        dialog.getContentPane().add(lblQuestion);
        dialog.getContentPane().add(txtQuestion);
        dialog.getContentPane().add(lblOption1);
        dialog.getContentPane().add(txtOption1);
        dialog.getContentPane().add(lblOption2);
        dialog.getContentPane().add(txtOption2);
        dialog.getContentPane().add(lblOption3);
        dialog.getContentPane().add(txtOption3);
        dialog.getContentPane().add(lblRight);
        dialog.getContentPane().add(txtRight);
        dialog.getContentPane().add(btnSave);
        dialog.getContentPane().add(btnCancel);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    //Dialog for DeleteQuestion
    private void showDeleteQuestionDialog() {
    	JDialog dialog = new JDialog(this, "Delete Question", true);
    	dialog.setSize(400, 180);
    	dialog.getContentPane().setBackground(LIGHT_BG);
    	dialog.getContentPane().setLayout(new GridLayout(2, 2, 10, 10));
    	((JPanel)dialog.getContentPane()).setBorder(new EmptyBorder(20, 20, 20, 20));
    	
    	JLabel lblID = new JLabel("Enter Question ID:");
    	lblID.setFont(new Font("Segoe UI", Font.BOLD, 13));
    	JTextField qnid = new JTextField();
    	qnid.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    	
    	JButton btnDelete = new JButton("Delete");
    	btnDelete.setBackground(DANGER_COLOR);
    	btnDelete.setForeground(Color.WHITE);
    	btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 13));
    	btnDelete.setFocusPainted(false);
    	btnDelete.addActionListener(new ActionListener() {
    		public void actionPerformed(ActionEvent e) {
    			if(qnid.getText().isEmpty()) {
    				JOptionPane.showMessageDialog(dialog, "Please enter Question ID","Empty Field",JOptionPane.ERROR_MESSAGE);
    			}
    			else {
    				try {
    					int id=Integer.parseInt(qnid.getText());
    					if(Questions.searchbyID(id)) {
    						int response=JOptionPane.showConfirmDialog(dialog, "Are you sure you want to delete Question #"+id+"?","Confirm Delete",JOptionPane.YES_NO_OPTION);
    						if(response==JOptionPane.YES_OPTION) {
    							Questions.deletequestions(id);
    							JOptionPane.showMessageDialog(dialog, "Question deleted successfully!","Success",JOptionPane.INFORMATION_MESSAGE);  
    							dialog.dispose();
    						}
    					}
    					else {
    						JOptionPane.showMessageDialog(dialog, "Question ID "+id+" does not exist!","Error",JOptionPane.ERROR_MESSAGE);
    					}
    				} catch(NumberFormatException ex) {
    					JOptionPane.showMessageDialog(dialog, "Please enter a valid number!","Invalid Input",JOptionPane.ERROR_MESSAGE);
    				}
    			}
    		}
    	});
    	
    	JButton btnCancel = new JButton("Cancel");
    	btnCancel.setBackground(new Color(149, 165, 166));
    	btnCancel.setForeground(Color.WHITE);
    	btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 13));
    	btnCancel.setFocusPainted(false);
    	btnCancel.addActionListener(e -> dialog.dispose());
    	
    	dialog.getContentPane().add(lblID);
    	dialog.getContentPane().add(qnid);
    	dialog.getContentPane().add(btnDelete);
    	dialog.getContentPane().add(btnCancel);
    	
    	dialog.setLocationRelativeTo(this);
    	dialog.setVisible(true);
    }
    
	 // Method to Show Update Question Popup
    private void showUpdateQuestionDialog() {
        JDialog dialog = new JDialog(this, "Update Question", true);
        dialog.setSize(500, 450);
        dialog.getContentPane().setBackground(LIGHT_BG);
        dialog.getContentPane().setLayout(new GridLayout(9, 2, 10, 10));
        ((JPanel)dialog.getContentPane()).setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblID = new JLabel("Question ID:");
        lblID.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField ID = new JTextField();
        ID.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblLevel = new JLabel("Difficulty Level:");
        lblLevel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        String[] levels = {"Beginner", "Intermediate", "Advanced"};
        JComboBox<String> cmbLevel = new JComboBox<>(levels);
        cmbLevel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(new Font("Segoe UI", Font.BOLD, 13));
        String[] categories = {"Sports", "History", "Java"};
        JComboBox<String> category = new JComboBox<>(categories);
        category.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JLabel lblQuestion = new JLabel("Question:");
        lblQuestion.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtQuestion = new JTextField();
        txtQuestion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblOption1 = new JLabel("Option 1:");
        lblOption1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtOption1 = new JTextField();
        txtOption1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblOption2 = new JLabel("Option 2:");
        lblOption2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtOption2 = new JTextField();
        txtOption2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblOption3 = new JLabel("Option 3:");
        lblOption3.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtOption3 = new JTextField();
        txtOption3.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel lblRight = new JLabel("Correct Answer:");
        lblRight.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JTextField txtRight = new JTextField();
        txtRight.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnSave = new JButton("Update");
        btnSave.setBackground(WARNING_COLOR);
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	if(ID.getText().isEmpty()) {
            		JOptionPane.showMessageDialog(dialog, "Please enter the Question ID!","Error",JOptionPane.ERROR_MESSAGE);
            	}
            	else {
            		try {
            			int id=Integer.parseInt(ID.getText());
            			String level = cmbLevel.getSelectedItem().toString();
            			String cat=category.getSelectedItem().toString();
            			if(Questions.searchbyID(id)) {
            				ArrayList<String> a=Questions.getqndetails(id);
            				// If empty, assign original values from database
            				String question = txtQuestion.getText().isEmpty() ? a.get(0) : txtQuestion.getText();
            				String option1 = txtOption1.getText().isEmpty() ? a.get(1) : txtOption1.getText();
            				String option2 = txtOption2.getText().isEmpty() ? a.get(2) : txtOption2.getText();
            				String option3 = txtOption3.getText().isEmpty() ? a.get(3) : txtOption3.getText();
            				String right = txtRight.getText().isEmpty() ? a.get(4) : txtRight.getText();
            				Questions.updatequestions(id, question, option1,option2, option3, right, level,cat);
            				JOptionPane.showMessageDialog(dialog, "Question #"+id+" updated successfully!","Update Success",JOptionPane.INFORMATION_MESSAGE);
            				dialog.dispose();
            			}
            			else {
            				JOptionPane.showMessageDialog(dialog, "Question ID: "+id+" does not exist!","Error",JOptionPane.ERROR_MESSAGE);
            			}
            		} catch(NumberFormatException ex) {
            			JOptionPane.showMessageDialog(dialog, "Please enter a valid number!","Invalid Input",JOptionPane.ERROR_MESSAGE);
            		}
            	}
            }
        });
        
        JButton btnCancel = new JButton("Cancel");
        btnCancel.setBackground(DANGER_COLOR);
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(e -> dialog.dispose());

        dialog.getContentPane().add(lblID);
        dialog.getContentPane().add(ID);
        dialog.getContentPane().add(lblLevel);
        dialog.getContentPane().add(cmbLevel);
        dialog.getContentPane().add(lblCategory);
        dialog.getContentPane().add(category);
        dialog.getContentPane().add(lblQuestion);
        dialog.getContentPane().add(txtQuestion);
        dialog.getContentPane().add(lblOption1);
        dialog.getContentPane().add(txtOption1);
        dialog.getContentPane().add(lblOption2);
        dialog.getContentPane().add(txtOption2);
        dialog.getContentPane().add(lblOption3);
        dialog.getContentPane().add(txtOption3);
        dialog.getContentPane().add(lblRight);
        dialog.getContentPane().add(txtRight);
        dialog.getContentPane().add(btnSave);
        dialog.getContentPane().add(btnCancel);

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    //For showing all user reports
	private void showUserReportsDialog() {
	    JDialog dialog = new JDialog(this, "All User Reports", true);
	    dialog.setSize(700, 400); 
	    dialog.getContentPane().setLayout(new BorderLayout(10, 10));
	    dialog.getContentPane().setBackground(LIGHT_BG);
	    ((JPanel)dialog.getContentPane()).setBorder(new EmptyBorder(15, 15, 15, 15));

	    JPanel headerPanel = new JPanel();
	    headerPanel.setBackground(PRIMARY_COLOR);
	    headerPanel.setLayout(new BorderLayout());
	    JLabel headerLabel = new JLabel("Player Quiz Reports");
	    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
	    headerLabel.setForeground(Color.WHITE);
	    headerLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
	    headerPanel.add(headerLabel);
	    
	    DefaultTableModel model = new DefaultTableModel();
	    model.addColumn("DateTime");
	    model.addColumn("Name");
	    model.addColumn("Level");
	    model.addColumn("Correct");
	    model.addColumn("Score");

	    JTable table = new JTable(model);
	    table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
	    table.setRowHeight(25);
	    table.setGridColor(new Color(189, 195, 199));
	    table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
	    table.getTableHeader().setBackground(DARK_BG);
	    table.getTableHeader().setForeground(Color.WHITE);
	    
	    JScrollPane detailTable = new JScrollPane(table);
	    detailTable.setBorder(new LineBorder(PRIMARY_COLOR, 2));
	    
	    Reports.getreports(model);
	    
	    dialog.getContentPane().add(headerPanel, BorderLayout.NORTH);
	    dialog.getContentPane().add(detailTable, BorderLayout.CENTER);

	    dialog.setLocationRelativeTo(this);
	    dialog.setVisible(true);
	}
	
	//Get statistical report of the program
    private void createReportDialog() {
        JDialog dialog = new JDialog(this, "Quiz Statistics", true);
        dialog.setSize(500, 400);
        dialog.getContentPane().setLayout(new BorderLayout(10, 10));
        dialog.getContentPane().setBackground(LIGHT_BG);

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(SUCCESS_COLOR);
        headerPanel.setLayout(new BorderLayout());
        JLabel headerLabel = new JLabel("Quiz Statistics & Leaderboard");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setBorder(new EmptyBorder(15, 15, 15, 15));
        headerPanel.add(headerLabel);

        // Stats panel with better styling
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(7, 1, 5, 8));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Labels with improved styling
        JLabel tp = new JLabel();
        tp.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tp.setForeground(PRIMARY_COLOR);
        
        JLabel hbeginner = new JLabel();
        hbeginner.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        hbeginner.setForeground(TEXT_COLOR);
        
        JLabel hintermediate = new JLabel();
        hintermediate.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        hintermediate.setForeground(TEXT_COLOR);
        
        JLabel hadvanced = new JLabel();
        hadvanced.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        hadvanced.setForeground(TEXT_COLOR);
        
        JLabel hsports = new JLabel();
        hsports.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        hsports.setForeground(TEXT_COLOR);
        
        JLabel hhistory = new JLabel();
        hhistory.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        hhistory.setForeground(TEXT_COLOR);
        
        JLabel hjava = new JLabel();
        hjava.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        hjava.setForeground(TEXT_COLOR);
        
        tp.setText("Total Players: " + Reports.getTotalPlayers());
        hbeginner.setText(Reports.getHighestLevel("Beginner"));
        hintermediate.setText(Reports.getHighestLevel("Intermediate"));
        hadvanced.setText(Reports.getHighestLevel("Advanced"));
        hsports.setText(Reports.getHighestSubject("Sports"));
        hhistory.setText(Reports.getHighestSubject("History"));
        hjava.setText(Reports.getHighestSubject("Java"));

        statsPanel.add(tp);
        statsPanel.add(hbeginner);
        statsPanel.add(hintermediate);
        statsPanel.add(hadvanced);
        statsPanel.add(hsports);
        statsPanel.add(hhistory);
        statsPanel.add(hjava);

        // Close button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(LIGHT_BG);
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        JButton btnClose = new JButton("Close");
        btnClose.setBackground(PRIMARY_COLOR);
        btnClose.setForeground(Color.WHITE);
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnClose.setFocusPainted(false);
        btnClose.addActionListener(e -> dialog.dispose());
        buttonPanel.add(btnClose);

        dialog.getContentPane().add(headerPanel, BorderLayout.NORTH);
        dialog.getContentPane().add(statsPanel, BorderLayout.CENTER);
        dialog.getContentPane().add(buttonPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(contentPane);
        dialog.setVisible(true);
    }
}