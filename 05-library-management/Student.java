public class Student extends Member {
    public Student(String id, String name) { super(id, name); }
    @Override public int maxBooks() { return 3; }
    @Override public int loanDays() { return 14; }
}
