import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book("111", "Война и мир", "Лев Толстой", 1869, 1300);
        Book book2 = new Book("222", "Анна Каренина", "Лев Толстой", 1877, 864);
        Book book3 = new Book("333", "Преступление и наказание", "Федор Достоевский", 1866, 600);
        Book book4 = new Book("444", "Идиот", "Федор Достоевский", 1869, 640);
        Book book5 = new Book("555", "Мастер и Маргарита", "Михаил Булгаков", 1967, 480);
        Book book6 = new Book("666", "Собачье сердце", "Михаил Булгаков", 1925, 192);

        library.add(book1);
        library.add(book2);
        library.add(book3);
        library.add(book4);
        library.add(book5);
        library.add(book6);

        System.out.println("Все книги:");
        System.out.println(library.getAll());

        System.out.println("\nПоиск книги:");
        System.out.println(library.findByIsbn("333"));

        System.out.println("\nПоиск отсутствующей книги:");
        System.out.println(library.findByIsbn("999"));

        System.out.println("\nКниги Льва Толстого:");
        System.out.println(library.titlesByAuthor("Лев Толстой"));

        System.out.println("\nГруппировка по авторам:");
        System.out.println(library.groupByAuthor());

        System.out.println("\nУдаление книги:");
        System.out.println(library.remove("666"));

        System.out.println("\nКниги после удаления:");
        System.out.println(library.getAll());

        try {
            Book badBook = new Book("777", "", "Неизвестный автор", 2020, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка создания книги: " + e.getMessage());
        }

        try {
            library.add(book1);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка добавления книги: " + e.getMessage());
        }
    }
}