import java.util.LinkedList;
import java.util.Queue;

public class Q19_HospitalQueue {
    public static void main(String[] args) {
        Queue<String> patients = new LinkedList<>();

        patients.add("Patient 1 - Ravi");
        patients.add("Patient 2 - Anu");
        patients.add("Patient 3 - Kiran");
        System.out.println("Waiting queue: " + patients);
        System.out.println("Next patient (peek): " + patients.peek());

        System.out.println();
        while (!patients.isEmpty()) {
            System.out.println("Now treating: " + patients.remove());
            System.out.println("Still waiting: " + patients);
        }
    }
}
