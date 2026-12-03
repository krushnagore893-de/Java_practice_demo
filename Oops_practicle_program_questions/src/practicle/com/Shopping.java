package practicle.com;

public class Shopping {

	
    int calculatePrice(int price){
		return price;
	}
	
	int calculatePrice(int price, int quantity) {
		
		int total = price * quantity;
		int discount = 0;
		
		if (total > 10000) {
            discount = 20;
        } else if (total > 5000) {
            discount = 10;
        }

        int finalPrice = total - (total * discount / 100);
		return finalPrice;
	}
	
	int calculatePrice(int price, int quantity, int discount) {
		
		int total = price * quantity;

        int finalPrice = total - (total * discount / 100);

        return finalPrice;
	}
	
	
}
