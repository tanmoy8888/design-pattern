package behavioural_design_pattern.iterator;

import java.util.ArrayList;
import java.util.List;

public class IteratorCaller {
    public static void main(String[] args) {
        Book b1 = new Book("Tintin");
        Book b2 = new Book("Asterix");
        List<Book> list= new ArrayList<>();
        list.add(b1);
        list.add(b2);
        
    }
}
