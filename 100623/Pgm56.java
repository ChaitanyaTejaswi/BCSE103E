public class Pgm56 {

    public static void main(String[] args) {
        Test1.checkNum(-10);
    }

}

class Test1 {

    public static void checkNum(int num) {
        if (num < 1) {
            throw new ArithmeticException("Number is Negative");
        } else {
            System.out.println(num * num);
        }
    }
}