import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private final Map<String, Book> books = new HashMap<>();

    public void add(Book x) {
        if (x == null) {
            throw new IllegalArgumentException("Книга не должна быть null");
        }

        if (books.containsKey(x.getIsbn())) {
            throw new IllegalArgumentException("Книга с таким ISBN уже существует");
        }

        books.put(x.getIsbn(), x);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(books.get(isbn));
    }

    public boolean remove(String isbn) {
        return books.remove(isbn) != null;
    }

    public List<Book> getAll() {
        return new ArrayList<>(books.values());
    }

    public List<String> titlesByAuthor(String author) {
        return books.values().stream()
                .filter(book -> book.getAuthor().equals(author))
                .sorted(Comparator.comparingInt(Book::getYear))
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }

    public Map<String, List<Book>> groupByAuthor() {
        return books.values().stream()
                .collect(Collectors.groupingBy(Book::getAuthor));
    }
}