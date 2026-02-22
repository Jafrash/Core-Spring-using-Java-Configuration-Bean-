package org.example;

public class CreditCardService implements PaymentService{

    public CreditCardService() {
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Making payment of amount: "+amount+" using Credit Card");
    }
}
