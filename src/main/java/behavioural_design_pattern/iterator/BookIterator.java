package behavioural_design_pattern.iterator;

import java.util.List;

public class BookIterator implements Iterator<Book> {
    private List<Book> list;
    int position =0;

    public BookIterator(List<Book> list){
        this.list=list;
    }
    @Override
    public boolean hasNext() {
        return position < this.list.size();
    }

    @Override
    public Book next() {
        return this.list.get(position++);
    }
}
