// std details: regno/name/mark1/mark2/total/arg
// mark1-mark2 passed as arg

import java.util.Scanner;

public class Pgm36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StdDetails ob = new StdDetails();
        ob.acceptStdDetails(sc);
        ob.printStdDetails();
    }
}

class StdDetails {
    String regno, name;
    int mark1, mark2, total;
    double avg;

    StdDetails() {
        regno = "";
        name = "";
        mark1 = 0;
        mark2 = 0;
        total = 0;
        avg = 0.0;
    }

    void acceptStdDetails(Scanner obj) {
        this.regno = obj.nextLine();
        this.name = obj.nextLine();
        this.mark1 = obj.nextInt();
        this.mark2 = obj.nextInt();
        calc();
    }

    void calc() {
        this.total = this.mark1 + this.mark2;
        this.avg = this.total / 2.0;
    }

    void printStdDetails() {
        System.out.println("Student Details: ");
        System.out.println("Registration Number: " + this.regno);
        System.out.println("Student Name: " + this.name);
        System.out.println("Mark in Paper 1: " + this.mark1);
        System.out.println("Mark in Paper 2: " + this.mark2);
        System.out.println("Total: " + this.total);
        System.out.println("Average: " + this.avg);
    }
}