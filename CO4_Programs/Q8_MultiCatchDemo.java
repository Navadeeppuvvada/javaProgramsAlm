import java.io.IOException;
import java.sql.SQLException;

public class Q8_MultiCatchDemo {

    static void work(int choice) throws IOException, SQLException {
        if (choice == 1) {
            throw new IOException("Problem while reading a file");
        } else if (choice == 2) {
            throw new SQLException("Problem while connecting to database");
        } else {
            System.out.println("No problem, work done");
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            try {
                work(i);
            } catch (IOException | SQLException e) {
                System.out.println("Multi-catch handled: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            }
        }
    }
}
