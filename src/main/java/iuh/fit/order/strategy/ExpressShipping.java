package iuh.fit.order.strategy;

public class ExpressShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Express shipping method");
    }
}