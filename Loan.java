import java.time.LocalDate;
public class Loan {
    public String isbn, memberId;
    public LocalDate issueDate, dueDate;
    public boolean returned;
    public Loan(String isbn, String memberId, LocalDate issue, LocalDate due, boolean returned) {
        this.isbn = isbn; this.memberId = memberId;
        this.issueDate = issue; this.dueDate = due; this.returned = returned;
    }
}