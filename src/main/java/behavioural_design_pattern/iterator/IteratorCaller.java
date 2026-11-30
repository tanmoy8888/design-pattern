package behavioural_design_pattern.iterator;

import java.util.ArrayList;
import java.util.List;

public class IteratorCaller {
    public static void main(String[] args) {
        Book b1 = new Book("Tintin");
        Book b2 = new Book("Asterix");
        Library library = new Library();
        library.addBook(b1);
        library.addBook(b2);

        Iterator<Book> itr= library.getCollection();
        System.out.println("Books in library.....");
        while (itr.hasNext()){
            System.out.println(itr.next().getTitle());
        }

    }
}
