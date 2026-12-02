import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Q5: Transport booking system logs each booking (ID, passenger name, destination)
 * using Consumer<Booking> inside a Java Stream pipeline.
 *
 * ANALYSIS - how Consumer enables side-effects without altering the data flow:
 *  - Consumer<T> accepts a value and returns void, so it cannot change or replace
 *    the element; it can only "observe" it (logging, printing, auditing).
 *  - peek(consumer) is an intermediate operation: each element is passed to the
 *    Consumer and then continues down the pipeline UNCHANGED, so filter/map/collect
 *    results are identical with or without logging.
 *  - The logging logic is separated from business logic (filtering, mapping),
 *    so it can be added, removed or swapped without touching the rest.
 *  - Consumers can be composed with andThen() (log + audit) and reused.
 *  - Note: peek() is mainly meant for debugging/logging; for the final side-effect
 *    on every element use forEach() (a terminal operation).
 */
public class Q5_TransportBookingConsumer {

    static class Booking {
        private final int id;
        private final String passengerName;
        private final String destination;

        Booking(int id, String passengerName, String destination) {
            this.id = id;
            this.passengerName = passengerName;
            this.destination = destination;
        }
        int getId()                { return id; }
        String getPassengerName()  { return passengerName; }
        String getDestination()    { return destination; }
    }

    public static void main(String[] args) {
        List<Booking> bookings = Arrays.asList(
            new Booking(101, "Aarav",  "Delhi"),
            new Booking(102, "Meera",  "Mumbai"),
            new Booking(103, "Rohan",  "Delhi"),
            new Booking(104, "Sneha",  "Chennai")
        );

        // Consumer<Booking>: pure side-effect (logging), returns nothing
        Consumer<Booking> logBooking = b -> System.out.println(
                "[LOG] Processing -> ID: " + b.getId()
              + ", Passenger: " + b.getPassengerName()
              + ", Destination: " + b.getDestination());

        // Logging integrated into the stream pipeline with peek()
        List<String> delhiPassengers = bookings.stream()
                .peek(logBooking)                                  // side-effect only, data unchanged
                .filter(b -> b.getDestination().equals("Delhi"))   // business logic
                .map(Booking::getPassengerName)                    // business logic
                .collect(Collectors.toList());

        System.out.println("\nPassengers travelling to Delhi: " + delhiPassengers);

        // Terminal-operation version using forEach
        System.out.println("\nUsing forEach (terminal):");
        bookings.stream().forEach(logBooking);
    }
}
