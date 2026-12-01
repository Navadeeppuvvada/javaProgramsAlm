import java.io.IOException;

class DataFormatException extends Exception {
    DataFormatException(String message) {
        super(message);
    }
}

public class Q2_ThrowDemo {

    static void processData(String data) throws IOException, DataFormatException {
        if (data == null) {
            throw new IOException("No data received");
        }
        if (!data.matches("[0-9]+")) {
            throw new DataFormatException("Data must contain only digits: " + data);
        }
        System.out.println("Data processed: " + data);
    }

    public static void main(String[] args) {
        String[] inputs = {"12345", "abc", null};

        for (String input : inputs) {
            try {
                processData(input);
            } catch (IOException e) {
                System.out.println("Built-in exception caught: " + e.getMessage());
            } catch (DataFormatException e) {
                System.out.println("Custom exception caught: " + e.getMessage());
            }
        }
    }
}
