package behavioural_design_pattern.command;

public class PizzaOrder implements Order{

    private Chef chef;

    public PizzaOrder(Chef chef){
        this.chef = chef;
    }
    @Override
    public void execute() {
        this.chef.cookPizza();
    }
}
