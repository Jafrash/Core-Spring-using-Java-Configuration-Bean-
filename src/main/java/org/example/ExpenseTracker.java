package org.example;

public class ExpenseTracker {
    PaymentService ps;


    public ExpenseTracker(PaymentService ps) {
        this.ps = ps;
    }

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }

    public void payRent(double amount){
        System.out.println("Paying rent of amount: "+amount);
        ps.makePayment(amount);
    }

    public void payElectricityBill(double amount){
        System.out.println("Paying Electricity bill of amount: "+amount);
        ps.makePayment(amount);
    }

    public void rechargeMobile(double amount){
        System.out.println("Recharging mobile of amount: "+amount);
        ps.makePayment(amount);
    }


}
