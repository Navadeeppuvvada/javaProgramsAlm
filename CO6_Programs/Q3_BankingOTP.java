import java.util.Random;
import java.util.Scanner;
import java.util.function.Supplier;

/**
 * Q3: Banking app uses Supplier<Double> to generate random OTP values
 * and uses them in transaction verification.
 */
public class Q3_BankingOTP {

    // Supplier<Double>: takes no input, produces a Double each time get() is called
    static final Random RANDOM = new Random();
    static final Supplier<Double> otpSupplier =
            () -> (double) (100000 + RANDOM.nextInt(900000));   // 6-digit OTP as Double

    static boolean verifyTransaction(double amount, double expectedOtp, double enteredOtp) {
        System.out.println("Verifying transaction of Rs." + amount + " ...");
        return expectedOtp == enteredOtp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount = 2500.0;
        double otp = otpSupplier.get();          // generated fresh on demand
        System.out.printf("OTP sent to your registered mobile: %.0f%n", otp);  // simulated SMS

        System.out.print("Enter OTP: ");
        double entered = sc.nextDouble();

        if (verifyTransaction(amount, otp, entered)) {
            System.out.println("OTP verified. Transaction SUCCESSFUL.");
        } else {
            System.out.println("Invalid OTP. Transaction DECLINED.");
        }

        // Each call to get() gives a new value (lazy generation)
        System.out.println("\nThree more OTPs from the same Supplier:");
        for (int i = 0; i < 3; i++) {
            System.out.printf("%.0f%n", otpSupplier.get());
        }
        sc.close();
    }
}
