// Find if the given character is vowel or not

import java.util.*;

class pgm8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        switch (Character.toLowerCase(ch)) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("A Vowel");
                break;
            default:
                System.out.println("Not a vowel");
                break;
        }
        sc.close();
    }
}