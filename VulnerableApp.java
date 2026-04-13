
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class VulnerableApp {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter username:");
        String username = sc.nextLine();

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test", "root", "1234");

        Statement stmt = conn.createStatement();

        // SQL Injection vulnerability
        String query = "SELECT * FROM users WHERE username = '" + username + "'";

        stmt.executeQuery(query);
    }
}
