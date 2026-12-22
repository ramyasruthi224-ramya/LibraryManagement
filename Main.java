import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.loadAll();
        LocalDate today = LocalDate.of(2026, 12, 7);

        System.out.println("Total Books: " + lib.books.size());
        System.out.println("--- Overdue ---");
        for (Loan l : lib.getOverdueLoans(today)) {
            Book b = lib.books.get(l.isbn);
            System.out.println(l.dueDate + " | " + l.isbn + " | " + (b != null ? b.title : "") + " | " + l.memberId);
        }
        System.out.println("Search garden: " + lib.searchByTitle("garden").size());
        System.out.println("Search THE: " + lib.searchByTitle("THE").size());
        System.out.println("Search tea: " + lib.searchByTitle("tea").size());
        System.out.println("--- Sorted First 3 ---");
        for (int i = 0; i < 3; i++) System.out.println(lib.sortByTitle().get(i).title);
    }
}