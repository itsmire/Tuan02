package iuh.fit.payment.decorator;

import iuh.fit.payment.strategy.PaymentStrategy;

public class DiscountDecorator extends PaymentDecorator {

    public DiscountDecorator(PaymentStrategy paymentStrategy) {
        super(paymentStrategy);
    }

    @Override
    public void pay(double amount) {

        double discount = amount * 0.1;

        System.out.println("Discount applied: " + discount);

        paymentStrategy.pay(amount - discount);
    }

}