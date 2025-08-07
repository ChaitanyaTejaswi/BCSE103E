public class Pgm35 {
    public static void main(String[] args) {
        Employee ob = new Employee("Chaitanya Tejaswi", 19, 500000.0);
        ob.printEmpDetails();
        ob.calculateIncentive();
        System.out.println("\n");
        Employee ob1 = new Employee("Random Person", 20, 800000.0);
        ob1.printEmpDetails();
        ob1.calculateIncentive();
    }
}

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    void calculateIncentive() {
        double inc;
        inc = this.salary * 0.1;
        System.out.println("Incentive: " + inc);
    }

    void printEmpDetails() {
        System.out.println("Employee Details:\n ");
        System.out.println("Employee Name: " + this.name);
        System.out.println("Employee Age: " + this.age);
        System.out.println("Employee Salary: " + this.salary);

    }

}