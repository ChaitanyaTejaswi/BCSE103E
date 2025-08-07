// Demonstration of public

package mypack;

import ValidPackageName.Pgm40;

public class Pgm40InnerClass {
    public static void main(String[] args) {
        Pgm40 obj = new Pgm40();
        System.out.println(obj.data);
        obj.msg();
    }
}
