package behavioural_design_pattern.template;

public class CallerTemplate {
    public static void main(String[] args) {
        CSVParser csvParser = new CSVParser();
        csvParser.dataParser();
    }
}
