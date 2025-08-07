package scope;

public class Dept {
    public void display() {
        System.out.println("This is department class");
    }

    public static void main(String[] args) {
        Dept obj = new Dept();
        obj.display();
    }
}