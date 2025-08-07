// Demonstration of abstract

public class Pgm42 extends Bike {

    void msg() {
        System.out.println("Running");
    }

    public static void main(String[] args) {
        Bike obj = new Pgm42();
        obj.msg();
    }
}

abstract class Bike {

    abstract void msg();
}