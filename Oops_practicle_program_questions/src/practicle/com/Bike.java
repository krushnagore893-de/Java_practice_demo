package practicle.com;

public class Bike extends Vehicle {

	Bike(String number, String brand, double Rental) {
		super( number, brand, Rental);
	}
	
	 @Override
	    double calculateRent(int days) {
	        System.out.println("Car: " + brand);
	        return super.calculateRent(days);
	    }
	 
	 @Override
	 void display() {
			super.display();
		}
}
