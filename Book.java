public class Book {
    public String isbn, title, author;
    public int year;
    public boolean available;
    public Book(String isbn, String title, String author, int year, boolean available) {
        this.isbn = isbn; this.title = title; this.author = author;
        this.year = year; this.available = available;
    }
}