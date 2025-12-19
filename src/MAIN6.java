class Subtract {

    void subtract(int a, int b) {
        System.out.println("Subtraction (int): " + (a - b));
    }

    void subtract(double a, double b) {
        System.out.println("Subtraction (double): " + (a - b));
    }

    void subtract(int a, int b, int c) {
        System.out.println("Subtraction (three ints): " + (a - b - c));
    }
}

public class MAIN6 {
    public static void main(String[] args) {
        Subtract s = new Subtract();

        s.subtract(10, 5);
        s.subtract(20.5, 10.2);
        s.subtract(30, 10, 5);
    }
}
