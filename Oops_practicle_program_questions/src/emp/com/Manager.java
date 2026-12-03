package emp.com;

class Manaager extends Employee {

	Manaager(String empName, double salary) {
		super(empName, salary);
		
  }
	

	@Override
	double calculateSalary() {
		double bonus = salary * 0.20;
		return salary + bonus;
	}
	
}

