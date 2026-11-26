public class Staff extends Member {
    public Staff(String id, String name) { super(id, name); }
    @Override public int maxBooks() { return 10; }
    @Override public int loanDays() { return 30; }
}
