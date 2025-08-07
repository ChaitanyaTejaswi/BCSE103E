// Demonstration of File Append

import java.io.PrintStream;

public class Pgm74 {
    public static void main(String[] args) {
        String data = "This is a text inside the file";
        try (PrintStream output = new PrintStream("output.txt")) {
            output.print(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
