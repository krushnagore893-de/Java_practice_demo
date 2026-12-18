package practicle.com;

public class Vehicle {

	String number;
	String brand;
	double Rental;
	
	Vehicle(String number, String brand, double Rental) {
		
		this.number = number;
		this.brand = brand;
		this.Rental = Rental;
		
	}
	
	double calculateRent(int days) {
        if (days <= 0) {
            System.out.println("no rental days!");
            return 0;
        }

        double totalRent = Rental * days;

        if (days > 15) {
            totalRent = totalRent - (totalRent * 20 / 100);
        } else if (days > 7) {
            totalRent = totalRent - (totalRent * 10 / 100);
        }

        return totalRent;
    }



	void display() {
		System.out.println("number --->" + number);
		System.out.println("brand ---> " + brand);
	}

	
	
	
}

