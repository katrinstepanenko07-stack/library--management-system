package library;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // код
        Library library = new Library();
        // Добавление книг
        library.addBook(new Book(1, "Война и мир",
                "Л.Н. Толстой", 1869, "978-5-17-090335-2"));
        library.addBook(new Book(2, "Преступление и наказание",
                "Ф.М. Достоевский", 1866, "978-5-17-090336-9"));
        library.addBook(new Book(3, "Анна Каренина",
                "Л.Н. Толстой", 1877, "978-5-17-090337-6"));
        library.addBook(new Book(4, "Идиот",
                "Ф.М. Достоевский", 1869, "978-5-17-090338-3"));

        System.out.println("=== ДОСТУПНЫЕ КНИГИ ===");
        List<Book> availableBooks = library.getAvailableBooks();
        for (Book book : availableBooks) {
            System.out.println(book);
        }

        System.out.println("\n=== ПОИСК КНИГ ПО АВТОРУ 'Л.Н. Толстой' ===");
        List<Book> tolstoyBooks = library.findBooksByAuthor("Л.Н. Толстой");
        for (Book book : tolstoyBooks) {
            System.out.println(book);
        }

        // Выдача книг
        System.out.println("\n=== ВЫДАЧА КНИГ ===");
        boolean borrow1 = library.borrowBook(1);
        System.out.println("Выдача книги ID=1: " + (borrow1 ? "Успешно" : "Не удалось"));

        boolean borrow2 = library.borrowBook(3);
        System.out.println("Выдача книги ID=3: " + (borrow2 ? "Успешно" : "Не удалось"));

        System.out.println("\n=== ДОСТУПНЫЕ КНИГИ ПОСЛЕ ВЫДАЧИ ===");
        availableBooks = library.getAvailableBooks();
        for (Book book : availableBooks) {
            System.out.println(book);
        }

        // Возврат книги
        System.out.println("\n=== ВОЗВРАТ КНИГИ ===");
        boolean return1 = library.returnBook(1);
        System.out.println("Возврат книги ID=1: " + (return1 ? "Успешно" : "Не удалось"));

        System.out.println("\n=== ВСЕ КНИГИ ===");
        List<Book> allBooks = library.getAllBooks();
        for (Book book : allBooks) {
            System.out.println(book);
        }

        // Вывод журнала операций
        library.printOperationLog(); Library library = new Library();
    }
}