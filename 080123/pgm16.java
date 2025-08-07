// Fidn if the given number is Prime Number or not

import java.util.Scanner;

public class pgm16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, i = 2;
        n = sc.nextInt();
        boolean flag = true;
        while (i < n / 2) {
            if (n % i == 0) {
                flag = false;
                break;
            }
            i++;
        }
        if (!flag) {
            System.out.println(n + " is not a Prime number");
        } else
            System.out.println(n + " is a Prime number");
        sc.close();
    }
}
