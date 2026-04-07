package com.automation.JavaBasics;

interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }
}

class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}

public class Main { // 👈 must be public and match file name
    public static void main(String[] args) {

        Payment p;

        p = new CreditCardPayment();
        p.pay(500);

        p = new UpiPayment();
        p.pay(1000);
    }
}