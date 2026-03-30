import java.sql.*;

public class InitializeTestData {
    public static void main(String[] args) {
        String dbUrl = "jdbc:sqlite:electiview.db";
        
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection(dbUrl);
            conn.createStatement().execute("PRAGMA foreign_keys = ON");
            
            // Insert only ADMIN user
            try {
                String sql = "INSERT INTO users (roll_number, password, name, email, user_type) VALUES ('ADM001', 'password123', 'Admin One', 'adm001@uni.edu', 'ADMIN')";
                conn.createStatement().executeUpdate(sql);
                System.out.println("✓ Inserted Admin: ADM001");
            } catch (SQLException e) {
                System.out.println("! Admin user already exists");
            }
            
            // Insert test courses (same as original project)
            String[] courses = {
                "('CS401', 'Software Design and Analysis', 3, 'UML modeling, design patterns, software architecture')",
                "('CS402', 'Machine Learning', 3, 'Neural networks, supervised learning, deep learning')",
                "('CS403', 'Cloud Computing', 3, 'AWS, Azure, distributed systems')",
                "('CS404', 'Mobile App Development', 3, 'Android, iOS, React Native')",
                "('CS405', 'Cybersecurity', 3, 'Network security, cryptography, ethical hacking')"
            };
            
            for (String course : courses) {
                try {
                    String sql = "INSERT INTO courses (course_code, course_title, credits, syllabus) VALUES " + course;
                    conn.createStatement().executeUpdate(sql);
                    System.out.println("✓ Inserted course: " + course);
                } catch (SQLException e) {
                    System.out.println("! Course already exists or error: " + course);
                }
            }
            
            // Insert Roll-ARN mapping for ADMIN only
            try {
                String sql = "INSERT INTO roll_arn_mapping (roll_number, arn_number, is_used) VALUES ('ADM001', 'ARN_ADMIN', 1)";
                conn.createStatement().executeUpdate(sql);
                System.out.println("✓ Inserted Roll-ARN mapping for Admin");
            } catch (SQLException e) {
                System.out.println("! Admin Roll-ARN mapping already exists");
            }
            
            // Insert Roll-ARN mappings for student registration
            String[] arnMappings = {
                "('STU001', 'ARN001')",
                "('STU002', 'ARN002')",
                "('ALM001', 'ARN003')",
                "('ALM002', 'ARN004')",
                "('ALM003', 'ARN005')",
                "('STU003', 'ARN006')"
            };
            
            for (String mapping : arnMappings) {
                try {
                    String sql = "INSERT INTO roll_arn_mapping (roll_number, arn_number, is_used) VALUES " + mapping;
                    conn.createStatement().executeUpdate(sql);
                } catch (SQLException e) {
                    // Silently skip if already exists
                }
            }
            System.out.println("✓ Roll-ARN mappings created for student/alumni registration");
            
            conn.close();
            System.out.println("\n✅ Test data initialization complete!");
            System.out.println("\n📋 Admin Login Credentials:");
            System.out.println("  Roll Number: ADM001");
            System.out.println("  Password:    password123");
            System.out.println("\n📝 Student/Alumni Registration:");
            System.out.println("  Use ARN codes: ARN001, ARN002, ARN003, ARN004, ARN005, ARN006");
            System.out.println("  Roll numbers: STU001, STU002, STU003, ALM001, ALM002, ALM003");
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
