public class Program10 {
    public static void main(String[] args) {
        String s = "12345";
        System.out.println("String value: " + s);
        System.out.println("Direct type conversion (int) s is not possible");
        int n = Integer.parseInt(s);
        System.out.println("Integer value using parseInt: " + n);
        System.out.println("Integer + 5 = " + (n + 5));
        int m = Integer.valueOf(s);
        System.out.println("Integer value using valueOf: " + m);
    }
}
