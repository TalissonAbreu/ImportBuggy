import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.logging.Logger;

public class BuggyExample {

    private static final Logger LOGGER = Logger.getLogger(BuggyExample.class.getName());
    private static String secretPassword = "admin"; // Hardcoded credential (Security Hotspot / Vulnerability)

    public static int divide(int a, int b) {
        if (b == 0) {
            return -1; // Code smell: sentinel return value instead of exception
        }
        return a / b;
    }

    public static void main(String[] args) throws Exception {
        int unusedVariable = 42; // Unused local variable (Code Smell)
        String userInput = "1 OR 1=1";

        // SQL Injection (Vulnerability)
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", secretPassword);
        Statement stmt = conn.createStatement();
        stmt.executeQuery("SELECT * FROM users WHERE id = " + userInput);

        // Division by zero (Bug)
        int zero = 0;
        int result = divide(10, zero);
        int crash = 10 / zero;

        System.out.println("Result: " + result + " / " + crash);
    }
}