package behavioural_design_pattern.command;

public class PastaOrder implements Order{

    private Chef chef;

    public PastaOrder(Chef chef){
        this.chef = chef;
    }
    @Override
    public void execute() {
        this.chef.cookPasta();
    }
}
