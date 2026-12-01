class Employee {
    double calculateSalary() {
        return 30000;
    }
}

class Manager extends Employee {
    double calculateSalary() {
        return super.calculateSalary() + 10000;
    }
}

public class Program09 {
    public static void main(String[] args) {
        Manager m = new Manager();
        System.out.println("Manager salary with incentives: " + m.calculateSalary());
        Employee e = new Employee();
        System.out.println("Employee salary: " + e.calculateSalary());
    }
}
