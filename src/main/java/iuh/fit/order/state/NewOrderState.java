package iuh.fit.order.state;

public class NewOrderState implements OrderState {

    @Override
    public void handle() {
        System.out.println("Checking order information...");
    }
}
