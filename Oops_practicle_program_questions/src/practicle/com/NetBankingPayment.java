package practicle.com;

public class NetBankingPayment extends Payment {

    @Override
    void makePayment(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        }
        else if (amount > 50000) {
            System.out.println("Transaction Limit Exceeded!");
            System.out.println("Maximum limit is Rs. 50,000");
        }
        else {
            System.out.println("Net Banking Payment Successful!");
            System.out.println("Paid Amount: Rs. " + amount);
        }
    }
}