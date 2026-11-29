package behavioural_design_pattern.command;

public class Waiter {
    private Order order;
    public Waiter(Order order){
        this.order = order;
    }
    public void takeOrder(){
        this.order.execute();
    }
}
