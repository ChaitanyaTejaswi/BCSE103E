import java.util.Scanner;

public class Pgm58 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        try {
            verify(age);
            System.out.println("Egligible to Vote");
        } catch (ArithmeticException e) {
            System.out.println("Not Egligible to Vote");
        } finally {
            sc.close();
        }
    }

    private static void verify(int age) throws ArithmeticException {
        if (age < 18) {
            throw new ArithmeticException();
        }
    }
}
