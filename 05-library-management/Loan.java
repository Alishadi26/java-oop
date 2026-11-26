import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    public static final double FINE_PER_DAY = 2.0;   // EGP

    private final Book book;
    private final Member member;
    private final LocalDate borrowed, due;
    private LocalDate returned;

    Loan(Book book, Member member, LocalDate borrowed) {
        this.book = book;
        this.member = member;
        this.borrowed = borrowed;
        this.due = borrowed.plusDays(member.loanDays());
    }

    public long daysLate(LocalDate today) {
        LocalDate end = returned != null ? returned : today;
        return Math.max(0, ChronoUnit.DAYS.between(due, end));
    }

    public double fine(LocalDate today) { return daysLate(today) * FINE_PER_DAY; }

    void close(LocalDate date) { returned = date; }
    public boolean isOpen() { return returned == null; }
    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getDue() { return due; }
    public LocalDate getBorrowed() { return borrowed; }
}
