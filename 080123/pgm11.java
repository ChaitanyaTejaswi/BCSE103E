// Print the numbers from 1 to 100, which are divisible by 6 and not by 4

/**
 * pgm11
 */
public class pgm11 {
    public static void main(String[] args) {
        int n = 1;
        while (n <= 100) {
            if (n % 6 == 0 && n % 4 != 0) {
                System.out.print(n + " ");
            }
            n++;
        }
    }
}