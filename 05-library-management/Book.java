import java.util.Objects;

/** A single physical copy is identified by its ISBN in this simple model. */
public class Book {
    private final String isbn, title, author;
    private final Genre genre;
    private boolean available = true;

    public Book(String isbn, String title, String author, Genre genre) {
        this.isbn = Objects.requireNonNull(isbn);
        this.title = Objects.requireNonNull(title);
        this.author = Objects.requireNonNull(author);
        this.genre = Objects.requireNonNull(genre);
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public Genre getGenre() { return genre; }
    public boolean isAvailable() { return available; }
    void setAvailable(boolean available) { this.available = available; }   // package-private: only Library changes it

    @Override public boolean equals(Object o) { return o instanceof Book b && b.isbn.equals(isbn); }
    @Override public int hashCode() { return isbn.hashCode(); }
    @Override public String toString() {
        return String.format("%-30s %-20s %-10s %s", title, author, genre, available ? "available" : "on loan");
    }
}
