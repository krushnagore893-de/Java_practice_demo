package emp.com;

class Tester extends Employee {

	Tester(String empName, double salary) {
		super(empName, salary);
	}
	
	@Override
	double calculateSalary() {
		double bouns = salary * 0.10;
		double bonus = 0;
		return salary + bonus;
	}
}