package behavioural_design_pattern.iterator;

import java.util.ArrayList;
import java.util.List;

public class Library implements BookCollection{
   private List<Book> list = new ArrayList<>();

   public void addBook(Book book){
       this.list.add(book);
   }

    @Override
    public Iterator<Book> getCollection() {
        return new BookIterator(list);
    }
}
