/** Inheritance hook: a Student and Staff member get different borrowing rules. */
public abstract class Member {
    private final String id, name;

    protected Member(String id, String name) { this.id = id; this.name = name; }

    public abstract int maxBooks();
    public abstract int loanDays();

    public String getId() { return id; }
    public String getName() { return name; }
    @Override public String toString() { return name + " (" + getClass().getSimpleName() + ")"; }
}
