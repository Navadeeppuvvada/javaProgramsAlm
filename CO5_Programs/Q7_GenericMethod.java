public class Q7_GenericMethod {

    static <T> void printArray(T[] arr) {
        for (T item : arr) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String[] names = {"Ravi", "Anu", "Kiran"};
        Integer[] numbers = {10, 20, 30, 40};
        Double[] marks = {88.5, 92.0};

        printArray(names);
        printArray(numbers);
        printArray(marks);
    }
}
