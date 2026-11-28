package dataaccess;

import java.util.List;
import storage.MemoryTable;

public final class LibraryRepository {
    public record Book(String isbn, String title, String author) {}
    public record Loan(String isbn, String memberId) {}

    private final MemoryTable<Book> books = new MemoryTable<>();
    private final MemoryTable<String> members = new MemoryTable<>();
    private final MemoryTable<Loan> loans = new MemoryTable<>();

    public Book book(String isbn) { return books.get(isbn); }
    public List<Book> books() { return books.values(); }
    public void saveBook(Book book) { books.put(book.isbn(), book); }
    public void deleteBook(String isbn) { books.remove(isbn); }
    public String memberName(String id) { return members.get(id); }
    public void saveMember(String id, String name) { members.put(id, name); }
    public Loan loan(String isbn) { return loans.get(isbn); }
    public List<Loan> loans() { return loans.values(); }
    public void saveLoan(String isbn, String id) { loans.put(isbn, new Loan(isbn, id)); }
    public void deleteLoan(String isbn) { loans.remove(isbn); }
}
