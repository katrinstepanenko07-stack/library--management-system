package library;

import java.util.ArrayList;
import java.util.List;

public class Library {
    // Поле для хранения книг
    private List<Book> books;

    // Конструктор
    public Library() {
        this.books = new ArrayList<>();
    }

    // Базовые методы:

    // 1. Добавить книгу в библиотеку
    public void addBook(Book book) {
        books.add(book);
    }

    // 2. Найти книгу по ID
    public Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;  // если книга не найдена
    }

    // 3. Получить все книги
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);  // возвращаем копию списка
    }

    // 4. Получить доступные книги
    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }
}