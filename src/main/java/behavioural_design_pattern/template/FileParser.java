package behavioural_design_pattern.template;

public abstract class FileParser {

    public void dataParser(){
        openFile();
        parsingFile();
        closeFile();
    }
    public void openFile(){
        System.out.println("Opening the file.......");
    }

    public void closeFile(){
        System.out.println("Closing the file.......");
    }

    public abstract void parsingFile();

}
