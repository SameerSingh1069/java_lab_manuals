package day12;

abstract class Payment {

    abstract void makePayment(double amount);

    void paymentSuccess() {
        System.out.println("Payment Successful.");
    }
}

class UPI extends Payment {

    void makePayment(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI.");
    }
}

class CreditCard extends Payment {

    void makePayment(double amount) {
        System.out.println("Paid Rs. " + amount + " using Credit Card.");
    }
}

public class OnlinePaymentGateway {

    public static void main(String[] args) {

        Payment p1 = new UPI();
        p1.makePayment(1500);
        p1.paymentSuccess();

        System.out.println();

        Payment p2 = new CreditCard();
        p2.makePayment(2500);
        p2.paymentSuccess();
    }
}