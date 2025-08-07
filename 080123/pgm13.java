// Reverse a given Number

import java.util.Scanner;

public class pgm13 {
    public static void main(String[] args) {
        int n, rev = 0, tmp;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        while (n != 0) {
            tmp = n % 10;
            rev = rev * 10 + tmp;
            n = n / 10;
        }
        System.out.println("Reverse is: " + rev);
        sc.close();
    }
}
