// Try with multiple catch

import java.util.Scanner;

public class Pgm55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {

            int a, b, result;
            System.out.println("Enter Two numbers");
            a = sc.nextInt();
            b = sc.nextInt();
            result = a / b;
            System.out.println("Result: " + result);
            System.out.print("Array size 10; Enter index: ");
            a = sc.nextInt();
            int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0 };
            System.out.println("At index " + a + ": " + arr[a]);
        } catch (ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
        } catch (ArithmeticException e) {
            e.printStackTrace();
        } catch (NullPointerException e) {
            e.printStackTrace();
        } finally {
            sc.close();
            System.out.println("\"Finally\" block");
        }
    }
}
