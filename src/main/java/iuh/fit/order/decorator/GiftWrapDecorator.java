package iuh.fit.order.decorator;

public class GiftWrapDecorator extends OrderDecorator {

    public GiftWrapDecorator(OrderService order){
        super(order);
    }

    @Override
    public double cost() {
        return order.cost() + 10;
    }

    @Override
    public String description() {
        return order.description() + " + Gift Wrap";
    }
}