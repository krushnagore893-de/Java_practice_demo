package practicle.com;

public class Main_class {
	
	public static void main(String[] args) {

		System.out.println("car");
		Car car = new Car("MH 20", "maroti", 2000);
		System.out.println( " car rent " +car.calculateRent(10));
		car.display();
		
		System.out.println(" ------- \n");
		
		System.out.println("bike");
		Bike bike = new Bike("MH 20 dd 3223", "TATA", 5000);
		System.out.println( " car rent " +bike.calculateRent(10));
		bike.display();

		
		
	}
	
}
