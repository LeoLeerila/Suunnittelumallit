package A18;

public class Book implements Cloneable{
    private String author;
    private String title;
    private String genre;

    public Book(String author, String title, String genre) {
        this.author = author;
        this.title = title;
        this.genre = genre;
    }

    public Book clone() {
        try {
            return (Book) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("how", e);
        }
    }

    @Override 
    public String toString() {
        return author + "\n" + title + "\n" + genre;
    }
}
