import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * Q1: A food delivery app uses Consumer<String> to print each order ID.
 * Shows how Consumer + forEach simplifies iteration.
 */
public class Q1_FoodDeliveryConsumer {
    public static void main(String[] args) {
        List<String> orderIds = Arrays.asList("ORD1001", "ORD1002", "ORD1003", "ORD1004");

        // Consumer<String> takes a String and returns nothing (void) -> ideal for "do something with each item"
        Consumer<String> printOrder = id -> System.out.println("Order ID: " + id);

        // --- Traditional iteration (index/loop management by us) ---
        System.out.println("Traditional for loop:");
        for (int i = 0; i < orderIds.size(); i++) {
            System.out.println("Order ID: " + orderIds.get(i));
        }

        // --- Simplified iteration with Consumer + forEach ---
        System.out.println("\nUsing Consumer<String> with forEach:");
        orderIds.forEach(printOrder);

        // Even shorter with a method reference
        System.out.println("\nUsing method reference:");
        orderIds.forEach(System.out::println);

        // Consumers can be chained with andThen()
        Consumer<String> notifyCustomer = id -> System.out.println("  -> Notification sent for " + id);
        System.out.println("\nChaining Consumers with andThen():");
        orderIds.forEach(printOrder.andThen(notifyCustomer));
    }
}
