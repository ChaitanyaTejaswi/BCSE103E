// Program 3

import java.io.*;

class pgm3 {
	public static void main(String args[]) {
		int a, b, c;
		try {
			InputStreamReader isr = new InputStreamReader(System.in);
			BufferedReader br = new BufferedReader(isr);
			String str = br.readLine();
			a = Integer.parseInt(str);
			System.out.println("Value of a is: " + a);
		} catch (Exception e) {
		}
	}

}