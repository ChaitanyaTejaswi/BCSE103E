// Demonstration of protected

package mypack;

import ValidPackageName.Pgm39;

public class Pgm39InnerClass extends Pgm39 {
    public static void main(String[] args) {
        Pgm39InnerClass obj = new Pgm39InnerClass();
        System.out.println(obj.data);
        obj.msg();
    }
}
