package iuh.fit.order.strategy;

public class StandardShipping implements ShippingStrategy {

    @Override
    public void ship() {
        System.out.println("Standard shipping method");
    }
}
