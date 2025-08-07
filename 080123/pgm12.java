// Find the sum of digits of a number

import java.util.Scanner;

public class pgm12 {
    public static void main(String[] args) {
        int n, tmp, sum = 0;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        while (n != 0) {
            tmp = n % 10;
            sum = sum + tmp;
            n = n / 10;
        }
        System.out.println("Sum is: " + sum);
        sc.close();
    }
}
