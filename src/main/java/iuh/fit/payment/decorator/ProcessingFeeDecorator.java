package iuh.fit.payment.decorator;

import iuh.fit.payment.strategy.PaymentStrategy;

public class ProcessingFeeDecorator extends PaymentDecorator {

    public ProcessingFeeDecorator(PaymentStrategy paymentStrategy) {
        super(paymentStrategy);
    }

    @Override
    public void pay(double amount) {

        double fee = amount * 0.05;

        System.out.println("Processing fee: " + fee);

        paymentStrategy.pay(amount + fee);
    }

}