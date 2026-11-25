package A18;

import java.util.ArrayList;

public class Recommendation implements Cloneable{
    private String targetAudience;
    private ArrayList<Book> books;

    public Recommendation(String targetAudience, ArrayList<Book> books) {
        this.targetAudience = targetAudience;
        this.books = books;
    }

    public Recommendation clone() {
        try {
            return (Recommendation) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("how", e);
        }
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public Book getBook(int index) {
        return books.get(index);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public void addBook(Book book) {
        books.add(book);
    }
}
