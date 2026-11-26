import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Coordinates books, members and loans.
 * Concepts: composition, collections (Map / List), streams, enforcing business rules in one place.
 */
public class Library {
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    private final List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        if (books.putIfAbsent(book.getIsbn(), book) != null) throw new LibraryException("Duplicate ISBN " + book.getIsbn());
    }

    public void addMember(Member m) { members.put(m.getId(), m); }

    public Loan borrow(String memberId, String isbn, LocalDate date) {
        Member m = member(memberId);
        Book b = book(isbn);
        if (!b.isAvailable()) throw new LibraryException("'" + b.getTitle() + "' is already on loan");
        if (openLoans(m).size() >= m.maxBooks()) throw new LibraryException(m.getName() + " reached the limit of " + m.maxBooks() + " books");
        if (outstandingFines(m, date) > 0) throw new LibraryException(m.getName() + " has overdue books");
        Loan loan = new Loan(b, m, date);
        b.setAvailable(false);
        loans.add(loan);
        return loan;
    }

    /** Returns the fine owed for this book (0 if on time). */
    public double returnBook(String isbn, LocalDate date) {
        Loan loan = loans.stream().filter(l -> l.isOpen() && l.getBook().getIsbn().equals(isbn)).findFirst()
            .orElseThrow(() -> new LibraryException("Book " + isbn + " is not on loan"));
        loan.close(date);
        loan.getBook().setAvailable(true);
        return loan.fine(date);
    }

    public List<Book> search(String text) {
        String q = text.toLowerCase();
        return books.values().stream()
            .filter(b -> b.getTitle().toLowerCase().contains(q) || b.getAuthor().toLowerCase().contains(q))
            .collect(Collectors.toList());
    }

    public Map<Genre, Long> countByGenre() {
        return books.values().stream().collect(Collectors.groupingBy(Book::getGenre, TreeMap::new, Collectors.counting()));
    }

    public List<Loan> overdue(LocalDate today) {
        return loans.stream().filter(l -> l.isOpen() && l.daysLate(today) > 0).collect(Collectors.toList());
    }

    public List<Loan> openLoans(Member m) {
        return loans.stream().filter(l -> l.isOpen() && l.getMember() == m).collect(Collectors.toList());
    }

    private double outstandingFines(Member m, LocalDate today) {
        return openLoans(m).stream().mapToDouble(l -> l.fine(today)).sum();
    }

    private Book book(String isbn) {
        Book b = books.get(isbn);
        if (b == null) throw new LibraryException("No book with ISBN " + isbn);
        return b;
    }

    private Member member(String id) {
        Member m = members.get(id);
        if (m == null) throw new LibraryException("No member with id " + id);
        return m;
    }

    public Collection<Book> allBooks() { return Collections.unmodifiableCollection(books.values()); }
}
