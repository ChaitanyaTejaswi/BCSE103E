// Lowercase to uppercase

import java.util.Scanner;

public class Pgm33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();

        String out = "";

        int length = s.length();
        int i = 0;

        while (i < length) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch -= 32;
            }
            out += ch;
            i++;
        }

        System.out.println("String in upperCase: " + out);

        out = out.toLowerCase();
        System.out.println("String in lowerCase: " + out);
        sc.close();
    }
}
