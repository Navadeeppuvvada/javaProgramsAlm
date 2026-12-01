import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Candidate {
    String name;
    int experience;

    Candidate(String name, int experience) {
        this.name = name;
        this.experience = experience;
    }

    public String toString() {
        return name + " (" + experience + " yrs)";
    }
}

public class Q15_CandidateComparator {
    public static void main(String[] args) {
        List<Candidate> list = new ArrayList<>();
        list.add(new Candidate("Ravi", 3));
        list.add(new Candidate("Anu", 5));
        list.add(new Candidate("Kiran", 3));
        list.add(new Candidate("Meena", 1));
        list.add(new Candidate("Bala", 5));

        Comparator<Candidate> byExperienceThenName =
            Comparator.comparingInt((Candidate c) -> c.experience)
                      .thenComparing(c -> c.name);

        list.sort(byExperienceThenName);

        for (Candidate c : list) {
            System.out.println(c);
        }
    }
}
