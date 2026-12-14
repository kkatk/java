import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private final int pages;

    public Book(String isbn, String title, String author, int year, int pages) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN не должен быть пустым");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Название не должно быть пустым");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Автор не должен быть пустым");
        }
        if (year < 1450 || year > 2026) {
            throw new IllegalArgumentException("Год должен быть от 1450 до 2026");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть больше 0");
        }

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.pages = pages;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Book)) {
            return false;
        }

        Book book = (Book) obj;
        return isbn.equals(book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return title + " - " + author + ", " + year + " г.";
    }
}