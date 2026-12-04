
package emp.com;

public class Employee_Main_class {

    public static void main(String[] args) {

        Employee m = new Manager("Krushna", 50000);
        Employee d = new Developer("Rahul", 20000);
        Employee t = new Tester("Rutik", 30000);

        System.out.println("Manager Salary: "
                + m.calculateSalary());

        System.out.println("Developer Salary: "
                + d.calculateSalary());

        System.out.println("Tester Salary: "
                + t.calculateSalary());
    }
}
