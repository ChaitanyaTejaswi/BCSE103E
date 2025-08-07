// Find if the given number is armstrong or not

import java.util.Scanner;

public class pgm15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, tmp, sum = 0;
        n = sc.nextInt();
        int original = n;
        while (n != 0) {
            tmp = n % 10;
            sum = sum + (int) Math.pow(tmp, 3);
            n = n / 10;
        }
        if (original == sum) {
            System.out.println(original + " is an Armstrong Number");
        } else {
            System.out.println(original + " is not an Armstrong Number");
        }
        sc.close();
    }
}
