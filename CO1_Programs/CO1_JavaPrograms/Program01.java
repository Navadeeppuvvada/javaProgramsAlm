public class Program01 {
    public static void main(String[] args) {
        double marks = 87.65;
        int grade = (int) marks;
        System.out.println("Marks (double): " + marks);
        System.out.println("Grade after explicit casting (int): " + grade);

        int m = 90;
        double d = m;
        System.out.println("Int to double automatically: " + d);

        int rounded = (int) Math.round(marks);
        System.out.println("Rounded grade: " + rounded);
    }
}
