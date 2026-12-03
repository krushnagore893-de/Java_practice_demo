package practicle.com;

import java.util.Scanner;

public class MainShopping_class {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Shopping s = new Shopping();

        System.out.println("Enter product price:");
        int price = sc.nextInt();

        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();

        System.out.println("Enter discount discount:");
        int discount = sc.nextInt();

     
        System.out.println(s.calculatePrice(price));

        System.out.println(s.calculatePrice(price, quantity));

        System.out.println(
                s.calculatePrice(price, quantity, discount));


        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Cash on Delivery");

        System.out.println("Enter your payment choice:");

        int choice = sc.nextInt();

        System.out.println("Your choice: " + choice);

        switch (choice) {

            case 1:
                System.out.println("You selected UPI.");
                break;

            case 2:
                System.out.println("You selected Credit Card.");
                break;

            case 3:
                System.out.println("You selected Cash on Delivery.");
                break;

            default:
                System.out.println("Invalid payment choice.");
        }

        
    }
}