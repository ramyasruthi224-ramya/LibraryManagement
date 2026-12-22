import java.util.*;
import java.io.*;
import java.time.LocalDate;

public class Library {
    public HashMap<String, Book> books = new HashMap<>();
    public ArrayList<Member> members = new ArrayList<>();
    public ArrayList<Loan> loans = new ArrayList<>();

    public void loadAll() {
        loadBooks("books.csv");
        loadMembers("members.csv");
        loadLoans("loans.csv");
    }

    public void loadBooks(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                books.put(p[0], new Book(p[0], p[1], p[2], Integer.parseInt(p[3]), Boolean.parseBoolean(p[4])));
            }
        } catch (Exception e) { System.out.println("No books.csv"); }
    }

    public void loadMembers(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                members.add(new Member(p[0], p[1]));
            }
        } catch (Exception e) { System.out.println("No members.csv"); }
    }

    public void loadLoans(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                loans.add(new Loan(p[0], p[1], LocalDate.parse(p[2]), LocalDate.parse(p[3]), Boolean.parseBoolean(p[4])));
            }
        } catch (Exception e) { System.out.println("No loans.csv"); }
    }

    // IMPORTANT: LocalDate.now() vadakudadu, today ni pass cheyali
    public ArrayList<Loan> getOverdueLoans(LocalDate today) {
        ArrayList<Loan> result = new ArrayList<>();
        for (Loan l : loans) {
            if (!l.returned && l.dueDate.isBefore(today)) result.add(l);
        }
        result.sort(Comparator.comparing(l -> l.dueDate));
        return result;
    }

    public ArrayList<Book> searchByTitle(String keyword) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : books.values())
            if (b.title.toLowerCase().contains(keyword.toLowerCase())) result.add(b);
        return result;
    }

    public ArrayList<Book> sortByTitle() {
        ArrayList<Book> list = new ArrayList<>(books.values());
        list.sort(Comparator.comparing(b -> b.title));
        return list;
    }
}