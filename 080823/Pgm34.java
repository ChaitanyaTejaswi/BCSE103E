// Read the String and display the strings without vowels

import java.util.Scanner;

public class Pgm34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();

        String out = "";

        out = s.replaceAll("[aeiouAEIOU]", "");

        System.out.println("String in upperCase: " + out);
        sc.close();
    }
}
