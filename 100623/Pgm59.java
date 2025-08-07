// Input using IO package

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Pgm59 {
    public static void main(String[] args) throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());
        int result = a * b;
        System.out.println(result);
    }
}
