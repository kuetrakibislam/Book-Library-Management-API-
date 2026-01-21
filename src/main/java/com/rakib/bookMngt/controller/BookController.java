package com.rakib.bookMngt.controller;

import com.rakib.bookMngt.model.Book;
import com.rakib.bookMngt.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    BookService bookService;

//    POST /api/books - Add a new book to the library
    @PostMapping
    public String saveBook(@RequestBody Book book) {
        bookService.saveBook(book);
        return "Book saved";
    }

//    GET /api/books - Get all books in the library
    @GetMapping({"/", " "})
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

//    GET /api/books/{id} - Get a specific book by ID
    @GetMapping("/{bookId}")
    public Book getBook(@PathVariable Long bookId) {
        return bookService.getBook(bookId);
    }

//    PUT /api/books/{id} - Update a specific book's information
    @PutMapping("/{bookId}")
    public String updateBook(@PathVariable long bookId, @RequestBody Book book ) {
        bookService.updateBook(bookId, book);
        return "Book updated";
    }

//    DELETE /api/books/{id} - Remove a book from the library
    @DeleteMapping("/{bookId}")
    public String deleteBook(@PathVariable Long bookId) {
        bookService.deleteBook(bookId);
        return "Book deleted";
    }

//    DELETE /api/books/ - Remove all the books from the library
    @DeleteMapping
    public String deleteAllBooks() {
        bookService.deleteAllBooks();
        return "All books deleted";
    }

    //Initially Load Data to Database
    @PostMapping("/load")
    public String loadBooks(){
        bookService.loadBooks();
        return "Books loaded";
    }
}
