// Find if the number is palindrome or not

import java.util.Scanner;

public class pgm14 {
    public static void main(String[] args) {
        int n, rev = 0, tmp;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int original = n;
        while (n != 0) {
            tmp = n % 10;
            rev = rev * 10 + tmp;
            n = n / 10;
        }
        if (original == rev)
            System.out.println(original + " is Palindrome");
        else
            System.out.println(original + " is not Palindrome");
        sc.close();
    }
}
