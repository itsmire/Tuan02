package iuh.fit;

import iuh.fit.factory.Database;
import iuh.fit.factory.DatabaseFactory;
import iuh.fit.order.Order;
import iuh.fit.order.decorator.BasicOrder;
import iuh.fit.order.decorator.GiftWrapDecorator;
import iuh.fit.order.decorator.OrderService;
import iuh.fit.order.state.*;
import iuh.fit.payment.strategy.CreditCardPayment;
import iuh.fit.payment.strategy.PaymentStrategy;
import iuh.fit.tax.strategy.TaxStrategy;
import iuh.fit.tax.strategy.VATTax;

public class Main {

    public static void main(String[] args) {

        // Factory Pattern
        Database db = DatabaseFactory.createDatabase("mysql");
        db.connect();

        // State Pattern
        Order order = new Order();

        order.setState(new NewOrderState());
        order.process();

        order.setState(new ProcessingState());
        order.process();

        order.setState(new DeliveredState());
        order.process();

        // Decorator Pattern
        OrderService service = new BasicOrder();
        service = new GiftWrapDecorator(service);

        System.out.println(service.description());
        System.out.println("Cost: " + service.cost());

        // Strategy Pattern (Tax)
        TaxStrategy tax = new VATTax();
        System.out.println("Tax: " + tax.calculateTax(100));

        // Strategy Pattern (Payment)
        PaymentStrategy payment = new CreditCardPayment();
        payment.pay(200);

    }
}