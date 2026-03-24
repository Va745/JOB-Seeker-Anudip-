package jobseekear;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	    private static final String URL      = "jdbc:mysql://localhost:3306/job_tracker";
	    private static final String USER     = "root";       // Change if needed
	    private static final String PASSWORD = "hari24"; // Change to your MySQL password

	    private static Connection connection = null;

	    // Private constructor - Singleton pattern
	    private DBConnection() {}

	    public static Connection getConnection() throws SQLException {
	        if (connection == null || connection.isClosed()) {
	            try {
	                Class.forName("com.mysql.cj.jdbc.Driver");
	                connection = DriverManager.getConnection(URL, USER, PASSWORD);
	            } catch (ClassNotFoundException e) {
	                throw new SQLException("MySQL JDBC Driver not found. Add mysql-connector-java to classpath.", e);
	            }
	        }
	        return connection;
	    }

	    public static void closeConnection() {
	        try {
	            if (connection != null && !connection.isClosed()) {
	                connection.close();
	                System.out.println("Database connection closed.");
	            }
	        } catch (SQLException e) {
	            System.err.println("Error closing connection: " + e.getMessage());
	        }
	    }
	}

