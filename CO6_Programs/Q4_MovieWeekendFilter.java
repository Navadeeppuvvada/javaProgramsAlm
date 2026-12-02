import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Q4: Movie ticket app uses filter() with a lambda to select only weekend shows.
 */
public class Q4_MovieWeekendFilter {

    static class Show {
        String movie;
        String day;
        Show(String movie, String day) { this.movie = movie; this.day = day; }
        String getDay()   { return day; }
        @Override public String toString() { return movie + " (" + day + ")"; }
    }

    public static void main(String[] args) {
        List<Show> shows = Arrays.asList(
            new Show("Inception", "Monday"),
            new Show("Interstellar", "Saturday"),
            new Show("Avatar", "Wednesday"),
            new Show("Oppenheimer", "Sunday"),
            new Show("Dune", "Friday"),
            new Show("Barbie", "Saturday")
        );

        // Lambda used as a Predicate<Show> inside filter()
        List<Show> weekendShows = shows.stream()
                .filter(s -> s.getDay().equalsIgnoreCase("Saturday")
                          || s.getDay().equalsIgnoreCase("Sunday"))
                .collect(Collectors.toList());

        System.out.println("Weekend shows:");
        weekendShows.forEach(System.out::println);
    }
}
