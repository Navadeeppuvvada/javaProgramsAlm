import java.util.function.Function;

/**
 * Q6: Lambda to convert a string to uppercase using Function<String, String>.
 */
public class Q6_UppercaseFunction {
    public static void main(String[] args) {
        // Function<T, R>: takes T, returns R
        Function<String, String> toUpper = s -> s.toUpperCase();

        // Equivalent using a method reference:
        Function<String, String> toUpperRef = String::toUpperCase;

        String input = "hello java lambda";
        System.out.println("Input     : " + input);
        System.out.println("Lambda    : " + toUpper.apply(input));
        System.out.println("Method ref: " + toUpperRef.apply(input));
    }
}
