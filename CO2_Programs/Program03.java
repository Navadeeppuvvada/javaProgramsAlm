class Square {
    int side;

    Square(int side) {
        this.side = side;
    }
}

class Demo {
    Demo(Square s) {
        System.out.println("Side: " + s.side);
        System.out.println("Area: " + (s.side * s.side));
    }
}

public class Program03 {
    public static void main(String[] args) {
        Square s = new Square(5);
        Demo d = new Demo(s);
    }
}
