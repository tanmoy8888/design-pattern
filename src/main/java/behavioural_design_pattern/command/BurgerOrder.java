package behavioural_design_pattern.command;

public class BurgerOrder implements Order{

    private Chef chef;

    public BurgerOrder(Chef chef){
        this.chef = chef;
    }
    @Override
    public void execute() {
        this.chef.cookBurger();
    }
}
