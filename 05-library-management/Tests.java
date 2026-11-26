import java.time.LocalDate;

public class Tests {
    static int passed = 0;
    static void check(boolean ok, String name) { if (!ok) throw new AssertionError("FAILED: " + name); passed++; }
    static void expectFail(Runnable r, String name) {
        try { r.run(); check(false, name); } catch (LibraryException e) { check(true, name); }
    }

    public static void main(String[] args) {
        Library lib = new Library();
        for (int i = 1; i <= 5; i++) lib.addBook(new Book("B" + i, "Book " + i, "Author " + i, Genre.values()[i % 5]));
        lib.addMember(new Student("S", "Stu"));
        lib.addMember(new Staff("T", "Tea"));
        LocalDate d = LocalDate.of(2026, 1, 1);

        expectFail(() -> lib.addBook(new Book("B1", "x", "y", Genre.FICTION)), "duplicate ISBN rejected");
        Loan l = lib.borrow("S", "B1", d);
        check(l.getDue().equals(d.plusDays(14)), "student loan is 14 days");
        check(lib.borrow("T", "B2", d).getDue().equals(d.plusDays(30)), "staff loan is 30 days");
        expectFail(() -> lib.borrow("T", "B1", d), "can't borrow a book on loan");
        lib.borrow("S", "B3", d);
        lib.borrow("S", "B4", d);
        expectFail(() -> lib.borrow("S", "B5", d), "student limit of 3 books");

        check(lib.overdue(d.plusDays(14)).isEmpty(), "not overdue on due date");
        check(lib.overdue(d.plusDays(15)).size() == 3, "overdue the day after");
        check(lib.returnBook("B1", d.plusDays(19)) == 5 * Loan.FINE_PER_DAY, "fine = 5 days x rate");
        check(lib.returnBook("B3", d.plusDays(3)) == 0, "no fine when on time");
        expectFail(() -> lib.borrow("S", "B5", d.plusDays(20)), "blocked while holding overdue book");
        expectFail(() -> lib.returnBook("B1", d), "can't return a book that isn't on loan");
        check(lib.search("book 2").size() == 1 && lib.search("AUTHOR").size() == 5, "case-insensitive search");
        check(lib.countByGenre().values().stream().mapToLong(Long::longValue).sum() == 5, "genre counts");
        System.out.println("Library: " + passed + " checks passed ✅");
    }
}
