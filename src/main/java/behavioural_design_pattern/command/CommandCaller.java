package behavioural_design_pattern.command;

public class CommandCaller {
    public static void main(String[] args) {
        Chef chef = new Chef();
        PizzaOrder pizzaOrder = new PizzaOrder(chef);
        Waiter waiter = new Waiter();
        waiter.takeOrder(pizzaOrder);

        PastaOrder pastaOrder = new PastaOrder(chef);
        waiter.takeOrder(pastaOrder);

        BurgerOrder burgerOrder = new BurgerOrder(chef);
        waiter.takeOrder(burgerOrder);
    }
}
