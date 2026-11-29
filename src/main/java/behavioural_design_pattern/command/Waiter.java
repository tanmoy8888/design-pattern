package behavioural_design_pattern.command;

public class Waiter {
    private Order order;

    public void takeOrder(Order order){
        this.order = order;
        this.order.execute();
    }
}
