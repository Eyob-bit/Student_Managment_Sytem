package attendance.services;

import java.sql.*;

public class DatabaseService {
    private static Connection connection;
    
    public static void initialize() {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connect to MySQL server
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/", 
                "root", 
                "" // ← PUT YOUR MYSQL PASSWORD HERE
            );
            
            // Create database and tables
            createDatabase();
            createTables();
            insertSampleData();
            
            System.out.println("✅ Database initialized successfully!");
            
        } catch (Exception e) {
            System.err.println("❌ Database initialization failed!");
            e.printStackTrace();
        }
    }
    
    private static void createDatabase() throws SQLException {
        String sql = "CREATE DATABASE IF NOT EXISTS attendance_system";
        connection.createStatement().execute(sql);
        connection.setCatalog("attendance_system");
    }
    
    private static void createTables() throws SQLException {
        String[] tables = {
            // Users table
            "CREATE TABLE IF NOT EXISTS users (" +
            "id INT PRIMARY KEY AUTO_INCREMENT," +
            "username VARCHAR(50) UNIQUE NOT NULL," +
            "password VARCHAR(100) NOT NULL," +
            "user_type VARCHAR(20) NOT NULL," +
            "email VARCHAR(100)," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
            ")",
            
            // Students table
            "CREATE TABLE IF NOT EXISTS students (" +
            "id INT PRIMARY KEY AUTO_INCREMENT," +
            "student_id VARCHAR(20) UNIQUE NOT NULL," +
            "name VARCHAR(100) NOT NULL," +
            "email VARCHAR(100)," +
            "department VARCHAR(50)," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
            ")"
        };
        
        for (String sql : tables) {
            connection.createStatement().execute(sql);
        }
    }
    
    private static void insertSampleData() throws SQLException {
        // Insert admin user
        String insertAdmin = "INSERT IGNORE INTO users (username, password, user_type, email) " +
                           "VALUES ('admin', 'admin123', 'ADMIN', 'admin@university.edu')";
        
        // Insert sample students
        String insertStudents = "INSERT IGNORE INTO students (student_id, name, email, department) VALUES " +
                              "('CS001', 'John Smith', 'john@edu.com', 'Computer Science'), " +
                              "('CS002', 'Sarah Johnson', 'sarah@edu.com', 'Computer Science'), " +
                              "('MA001', 'Michael Brown', 'michael@edu.com', 'Mathematics'), " +
                              "('PH001', 'Emily Davis', 'emily@edu.com', 'Physics'), " +
                              "('CH001', 'Robert Wilson', 'robert@edu.com', 'Chemistry')";
        
        connection.createStatement().execute(insertAdmin);
        connection.createStatement().execute(insertStudents);
    }
    
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/attendance_system", 
                "root", 
                "" // ← PUT YOUR MYSQL PASSWORD HERE
            );
        }
        return connection;
    }
}