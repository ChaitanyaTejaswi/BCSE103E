// Demonstration of final

public class Pgm41 {
    public static void main(String[] args) {
        FinalInnerClass obj = new FinalInnerClass();
        obj.msg();
    }
}

final class FinalInnerClass {

    void msg() {
        System.out.println("In a final class");
    }
}