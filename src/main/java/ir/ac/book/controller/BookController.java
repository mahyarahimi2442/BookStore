package ir.ac.book.controller;

import ir.ac.book.dto.BookSaveRequest;
import ir.ac.book.model.Book;
import ir.ac.book.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(allowedHeaders = "*",origins = "*")
@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
   private BookService bookService;
    @PostMapping("/save")
    public ResponseEntity<Book> createTask(@RequestBody @Validated BookSaveRequest bookSaveRequest) {
        Book book = new Book();
        book.setTitle(bookSaveRequest.getTitle());
        book.setAuthor(bookSaveRequest.getAuthor());
        book.setImage(bookSaveRequest.getImage());
        book.setCount(bookSaveRequest.getCount());
        bookService.saveBook(book);
        return ResponseEntity.ok(book);
    }
    @GetMapping("/delete")
    public void deleteBook(@RequestParam int id) {

        bookService.deleteBook(id);
    }

    @GetMapping("/update")
    public void updateBook(@RequestParam Book book) {
        bookService.updateBook(book);
    }

    @GetMapping("/list")
    public List<Book> list() {
        return bookService.getAllBooks();

    }
    @GetMapping("/admin")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public String admin() {
        return "admin";
    }

    @GetMapping("/user")
    @PreAuthorize("hasAnyRole('USER')")
    public String user() {
        return "user";
    }
}
