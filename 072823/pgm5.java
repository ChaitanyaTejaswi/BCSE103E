// Vote egligibility

import java.util.*;

class pgm5 {
	public static void main(String args[]) {
		int age;
		Scanner sc = new Scanner(System.in);
		age = sc.nextInt();
		if (age >= 18)
			System.out.println("Egligible to vote: " + age);
		else
			System.out.println("Not Egligible: " + age);
		sc.close();
	}
}