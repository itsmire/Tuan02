package iuh.fit.order.decorator;

public class BasicOrder implements OrderService {

    @Override
    public double cost() {
        return 100;
    }

    @Override
    public String description() {
        return "Basic Order";
    }
}