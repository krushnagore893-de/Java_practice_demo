
package emp.com;

class Manager extends Employee {

    Manager(String empName, double salary) {
        super(empName, salary);
    }

    @Override
    double calculateSalary() {

        double bonus = salary * 0.20;

        return salary + bonus;
    }
}
