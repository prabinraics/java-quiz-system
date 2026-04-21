package javafinalcli;
import java.util.Scanner;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class UserDashboard {
	Scanner obj=new Scanner(System.in);
	private String userName;
	private String userLevel;
	
	public void userlogin() {
		System.out.println("Enter your name: ");
		String name=obj.next();
		String level;
		while(true) {
			System.out.println("1.Beginner\n2.Intermediate\n3.Advanced");
			System.out.println("Choose a level(1/2/3):");
			level=obj.next();
			if(level.equals("1")||level.equals("2")||level.equals("3")) {
				if (level.equals("1")) {
				    level = "Beginner";
				} else if (level.equals("2")) {
				    level = "Intermediate";
				} else if (level.equals("3")) {
				    level = "Advanced";
				}
				break;
			}
			else {
				System.out.println("Invalid level choice. Please choose again");
			}
		}
		Login l=new Login();
		SignUp s=new SignUp();
		if(l.login(name, level)) {
			System.out.println("Login Successful!!\n");
			this.userName = name;
			this.userLevel = level;
			userdashboard();
		}
		else {
			s.signup(name, level);
			System.out.println("Registration Succesful!!");
			this.userName = name;
			this.userLevel = level;
			userdashboard();
		}
	}
	
	public void userdashboard() {
		while(true) {
			System.out.println("\n\n=== Welcome " + userName + " (" + userLevel + ") ===");
			System.out.println("1. View My Scores (Full Details)");
			System.out.println("2. View Short Details");
			System.out.println("3. Statistical Summary");
			System.out.println("4. View Leaderboard");
			System.out.println("5. Logout");
			System.out.print("Enter your choice (1/2/3/4/5): ");
			
			String choice = obj.next();
			
			switch(choice) {
				case "1":
					viewFullDetails();
					break;
				case "2":
					viewShortDetails();
					break;
				case "3":
					viewStatisticalSummary();
					break;
				case "4":
					viewLeaderboard();
					break;
				case "5":
					System.out.println("Logging out...");
					return;
				default:
					System.out.println("Invalid choice! Please try again.");
			}
		}
	}
	
	private void viewFullDetails() {
		String url = "jdbc:mysql://localhost:3306/javacompetition";
		String username = "root";
		String password = "";
		
		try (Connection conn = DriverManager.getConnection(url, username, password)) {
			String query = "SELECT * FROM userdetails WHERE Name = ? AND level = ?";
			PreparedStatement pst = conn.prepareStatement(query);
			pst.setString(1, userName);
			pst.setString(2, userLevel);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				int competitorID = rs.getInt("CompetitorID");
				String name = rs.getString("Name");
				String level = rs.getString("level");
				int sports = rs.getInt("Sports");
				int history = rs.getInt("History");
				int java = rs.getInt("Java");
				
				// Calculate overall score (average of 3 subjects)
				double overallScore = (sports + history + java) / 3.0;
				
				System.out.println("\nFull Details for CompetitorID " + competitorID + ":");
				System.out.printf("CompetitorID %d, name %s. %s is a %s and received these scores: %d, %d, %d. This gives %s an overall score of %.1f.\n", 
				                  competitorID, name, name, level, sports, history, java, 
				                  (name.toLowerCase().endsWith("s") ? name : name), overallScore);
			}
		} catch (SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
	
	private void viewShortDetails() {
		String url = "jdbc:mysql://localhost:3306/javacompetition";
		String username = "root";
		String password = "";
		
		try (Connection conn = DriverManager.getConnection(url, username, password)) {
			String query = "SELECT * FROM userdetails WHERE Name = ? AND level = ?";
			PreparedStatement pst = conn.prepareStatement(query);
			pst.setString(1, userName);
			pst.setString(2, userLevel);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				int competitorID = rs.getInt("CompetitorID");
				String name = rs.getString("Name");
				int sports = rs.getInt("Sports");
				int history = rs.getInt("History");
				int java = rs.getInt("Java");
				
				// Calculate overall score
				double overallScore = (sports + history + java) / 3.0;
				
				// Get initials
				String[] parts = name.split(" ");
				String initials = "";
				for(String part : parts) {
					if(part.length() > 0) {
						initials += part.charAt(0);
					}
				}
				
				System.out.println("\nShort Details for CompetitorID " + competitorID + ":");
				System.out.printf("CN %d (%s) has an overall score of %.1f.\n", 
				                  competitorID, initials, overallScore);
			}
		} catch (SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
	
	private void viewStatisticalSummary() {
		String url = "jdbc:mysql://localhost:3306/javacompetition";
		String username = "root";
		String password = "";
		
		try (Connection conn = DriverManager.getConnection(url, username, password)) {
			System.out.println("\nStatistical Summary:");
			
			// 1. Total number of competitors in this level
			String countQuery = "SELECT COUNT(*) as total FROM userdetails WHERE level = ?";
			PreparedStatement pst1 = conn.prepareStatement(countQuery);
			pst1.setString(1, userLevel);
			ResultSet rs1 = pst1.executeQuery();
			int totalCompetitors = 0;
			if(rs1.next()) {
				totalCompetitors = rs1.getInt("total");
			}
			System.out.println("• Total number of competitors: " + totalCompetitors);
			
			// 2. Competitor with highest score
			String topQuery = "SELECT CompetitorID, Name, Sports, History, Java, " +
			                  "(Sports + History + Java) / 3.0 as OverallScore " +
			                  "FROM userdetails WHERE level = ? " +
			                  "ORDER BY OverallScore DESC LIMIT 1";
			PreparedStatement pst2 = conn.prepareStatement(topQuery);
			pst2.setString(1, userLevel);
			ResultSet rs2 = pst2.executeQuery();
			
			if(rs2.next()) {
				String topName = rs2.getString("Name");
				double topScore = rs2.getDouble("OverallScore");
				System.out.printf("• Competitor with the highest score: %s with an overall score of %.1f\n", 
				                  topName, topScore);
			}
			
			// 3. Frequency of individual scores
			System.out.println("• Frequency of individual scores:");
			
			// Get all individual scores
			String scoresQuery = "SELECT Sports, History, Java FROM userdetails WHERE level = ?";
			PreparedStatement pst3 = conn.prepareStatement(scoresQuery);
			pst3.setString(1, userLevel);
			ResultSet rs3 = pst3.executeQuery();
			
			// Use HashMap to count frequency - will auto-create entries as needed
			Map<Integer, Integer> frequency = new HashMap<>();
			
			while(rs3.next()) {
				int sports = rs3.getInt("Sports");
				int history = rs3.getInt("History");
				int java = rs3.getInt("Java");
				
				// Use getOrDefault to avoid NullPointerException
				frequency.put(sports, frequency.getOrDefault(sports, 0) + 1);
				frequency.put(history, frequency.getOrDefault(history, 0) + 1);
				frequency.put(java, frequency.getOrDefault(java, 0) + 1);
			}
			
			// Print frequency table (sorted by score)
			if(!frequency.isEmpty()) {
				System.out.print("  Score:     ");
				frequency.keySet().stream().sorted().forEach(score -> 
					System.out.printf("%-3d ", score)
				);
				System.out.println();
				
				System.out.print("  Frequency: ");
				frequency.keySet().stream().sorted().forEach(score -> 
					System.out.printf("%-3d ", frequency.get(score))
				);
				System.out.println();
			} else {
				System.out.println("  No score data available.");
			}
			
		} catch (SQLException e) {
			System.out.println("Error: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	private void viewLeaderboard() {
		String url = "jdbc:mysql://localhost:3306/javacompetition";
		String username = "root";
		String password = "";
		
		try (Connection conn = DriverManager.getConnection(url, username, password)) {
			String query = "SELECT CompetitorID, Name, level, Sports, History, Java, " +
			               "(Sports + History + Java) / 3.0 as OverallScore " +
			               "FROM userdetails WHERE level = ? ORDER BY OverallScore DESC";
			PreparedStatement pst = conn.prepareStatement(query);
			pst.setString(1, userLevel);
			
			ResultSet rs = pst.executeQuery();
			System.out.println("\n" + "=".repeat(80));
			System.out.println(String.format("%-20s LEADERBOARD", userLevel.toUpperCase()));
			System.out.println("=".repeat(80));
			System.out.println(String.format("%-5s %-6s %-20s %-8s %-8s %-8s %-10s", 
			                   "Rank", "ID", "Name", "Sports", "History", "Java", "Overall"));
			System.out.println("-".repeat(80));
			
			int rank = 1;
			while(rs.next()) {
				int id = rs.getInt("CompetitorID");
				String name = rs.getString("Name");
				int sports = rs.getInt("Sports");
				int history = rs.getInt("History");
				int java = rs.getInt("Java");
				double overall = rs.getDouble("OverallScore");
				
				// Highlight current user
				String marker = name.equals(userName) ? "►" : " ";
				
				System.out.printf("%s%-3d %-6d %-20s %-8d %-8d %-8d %.1f\n", 
				                  marker, rank, id, name, sports, history, java, overall);
				rank++;
			}
			
			System.out.println("=".repeat(80) + "\n");
			
		} catch (SQLException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}