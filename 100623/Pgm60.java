// User Defined Exception

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Pgm60 {
    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        System.out.print("Mark: ");
        int marks = Integer.parseInt(br.readLine());
        try {
            if (marks < 0) {
                throw new MyException("Mark is Negative");
            } else {
                throw new MyException("Mark is Positive");
            }
        } catch (MyException e) {
            e.printStackTrace();
        }
    }
}

final class MyException extends Exception {
    public MyException(String str) {
        System.out.println(str);
    }
} 