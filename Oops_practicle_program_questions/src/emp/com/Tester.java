
package emp.com;

class Tester extends Employee {

    Tester(String empName, double salary) {
        super(empName, salary);
    }

    @Override
    double calculateSalary() {

        double bonus = salary * 0.10;

        return salary + bonus;
    }
}
