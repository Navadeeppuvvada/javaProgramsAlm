import java.util.HashMap;
import java.util.Map;

public class Q10_EmployeeMap {
    public static void main(String[] args) {
        Map<Integer, String> employees = new HashMap<>();

        employees.put(101, "Ravi");
        employees.put(102, "Anu");
        employees.put(103, "Kiran");

        int id = 102;
        System.out.println("Name of employee " + id + " : " + employees.get(id));
        System.out.println("Name of employee 999 : " + employees.get(999));

        System.out.println();
        System.out.println("Adding ID 102 again with a different name");
        employees.put(102, "Meena");
        System.out.println("Name of employee 102 now : " + employees.get(102));
        System.out.println("Map size = " + employees.size());
    }
}
