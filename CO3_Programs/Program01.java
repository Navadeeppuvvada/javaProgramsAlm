class Demo {
    final int MAX = 100;

    final void show() {
        System.out.println("Final method show() with final variable MAX = " + MAX);
    }
}

final class Settings {
    void print() {
        System.out.println("Final class Settings cannot be extended");
    }
}

public class Program01 {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.show();
        System.out.println("Final variable value cannot be changed");
        System.out.println("Final method cannot be overridden");
        Settings s = new Settings();
        s.print();
    }
}
