
package emp.com;

class Developer extends Employee {

    Developer(String empName, double salary) {
        super(empName, salary);
    }

    @Override
    double calculateSalary() {

        double bonus = salary * 0.15;

        return salary + bonus;
    }
}
