// Demonstration of In-built Packages

import java.util.Scanner;

public class Pgm48 {
    public static void main(String[] args) {
        int length, number;
        int rad;
        double area;
        String message;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter radius");
        rad = sc.nextInt();
        area = Math.PI * Math.pow(rad, 2);
        System.out.println("Area of circle: " + area);

        System.out.println("Enter the string");
        message = sc.next();
        length = message.length();
        System.out.println("Length: " + length);

        System.out.println("Enter the number");
        number = sc.nextInt();
        String binary = Integer.toBinaryString(number);
        System.out.println("Binary: " + binary);
    }

}