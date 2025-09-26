import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Replace with your actual database URL, username, and password
            String url = "jdbc:mysql://127.0.0.1:3306/Formvalidation";
            String user = "root";
            String password = "Root@404";

            // Establish the connection
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connection successful!");

        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }


    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }



    public static void saveData (String firstName , String lastName, int age) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = getConnection();
            if (conn != null){
                String sql = "INSERT INTO Forms (firstname, lastname, age) VALUES (?, ?, ?)";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1,firstName);
                pstmt.setString(2,lastName);
                pstmt.setInt(3,age);

                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0){
                    System.out.println("DATA SAVED SUCCESSFULLY");
                }

            }

        } catch (Exception e) {
            System.err.println("Error saving data: " + e.getMessage());
            e.printStackTrace();

        } finally {
            try {
                if(pstmt != null) pstmt.close();
                closeConnection(conn);
            } catch (Exception e) {
                System.err.println("Error Closing Resources : " + e.getMessage());
            }
        }   
    }

    // Optional: Temporary main method to test the save functionality
    public static void main(String[] args) {
        saveData("Test", "User",30);
    }
}


     // to run java -cp "lib/mysql-connector-j-9.4.0.jar;bin" connect