import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Q6_ByteStreamDemo {
    public static void main(String[] args) {
        String details = "Id: 101, Name: Ravi, Salary: 45000";

        try {
            FileOutputStream fos = new FileOutputStream("employee.dat");
            fos.write(details.getBytes());
            fos.close();
            System.out.println("Employee details written to file");
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        try {
            FileInputStream fis = new FileInputStream("employee.dat");
            int b;
            System.out.print("Data read from file: ");
            while ((b = fis.read()) != -1) {
                System.out.print((char) b);
            }
            System.out.println();
            fis.close();
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }
    }
}
