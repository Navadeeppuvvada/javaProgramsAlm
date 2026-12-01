class University {
    static int totalStudents = 0;
    String studentName;

    University(String studentName) {
        this.studentName = studentName;
        totalStudents++;
    }

    void display() {
        System.out.println("Student Name: " + studentName);
    }
}

public class Program14 {
    public static void main(String[] args) {
        University u1 = new University("Avinash");
        University u2 = new University("Ravi");
        University u3 = new University("Kiran");
        u1.display();
        u2.display();
        u3.display();
        System.out.println("Total Students: " + University.totalStudents);
    }
}
