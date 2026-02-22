package org.example;

public class DebitCardService implements PaymentService{

    public DebitCardService() {
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Making payment of amount: "+amount+" using Debit Card");
    }
}
