// Demonstration of throws

public class Pgm57 {

    public static void main(String[] args) {
        try {
            System.out.println(divideNum(10, 0));
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }
    }

    public static int divideNum(int m, int n) throws ArithmeticException {
        int div = m / n;
        return div;
    }

}
