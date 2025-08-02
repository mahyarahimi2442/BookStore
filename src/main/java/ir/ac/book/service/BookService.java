package ir.ac.book.service;

import ir.ac.book.model.Book;

import java.util.List;

public interface BookService {
    void saveBook(Book book);
    List<Book> getAllBooks();

    void deleteBook(int id);

    void updateBook(Book book);
}
