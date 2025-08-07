// Find if the given character is alphabet or not

import java.util.*;

class pgm7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);
        if (Character.isLetter(c))
            System.out.println("A Character");
        else
            System.out.println("Not A Character");
        sc.close();
    }
}