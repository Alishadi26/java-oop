import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook(new Book("978-0132", "Intro to Java Programming", "Y. Daniel Liang", Genre.TECHNOLOGY));
        lib.addBook(new Book("978-0262", "Introduction to Algorithms", "Cormen et al.", Genre.TECHNOLOGY));
        lib.addBook(new Book("978-0553", "A Brief History of Time", "Stephen Hawking", Genre.SCIENCE));
        lib.addBook(new Book("978-0141", "The Alchemist", "Paulo Coelho", Genre.FICTION));
        lib.addMember(new Student("S1", "Ali"));
        lib.addMember(new Staff("T1", "Dr. Ahmed"));

        LocalDate day0 = LocalDate.of(2026, 11, 1);
        lib.borrow("S1", "978-0132", day0);
        lib.borrow("T1", "978-0262", day0);

        try {
            lib.borrow("S1", "978-0262", day0);
        } catch (LibraryException e) {
            System.out.println("Refused: " + e.getMessage());
        }

        LocalDate later = day0.plusDays(20);
        System.out.println("\nOverdue on " + later + ":");
        lib.overdue(later).forEach(l ->
            System.out.printf("  %s has '%s' (%d days late, fine %.0f EGP)%n",
                l.getMember(), l.getBook().getTitle(), l.daysLate(later), l.fine(later)));

        double fine = lib.returnBook("978-0132", later);
        System.out.printf("%nAli returned the Java book and paid %.0f EGP%n", fine);

        System.out.println("\nCatalog:");
        lib.allBooks().forEach(b -> System.out.println("  " + b));
        System.out.println("\nBooks per genre: " + lib.countByGenre());
        System.out.println("Search 'intro': " + lib.search("intro").size() + " results");
    }
}
