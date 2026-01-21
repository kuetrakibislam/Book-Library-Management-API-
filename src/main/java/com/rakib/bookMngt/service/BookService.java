package com.rakib.bookMngt.service;

import com.rakib.bookMngt.model.Book;
import com.rakib.bookMngt.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class BookService {
    @Autowired
    BookRepo repo;

    public void saveBook(Book book) {
        repo.save(book);
    }

    public List<Book> getAllBooks() {
        List<Book> books = repo.findAll();
        return books;
    }

    public Book getBook(Long bookId) {
        return repo.findById(bookId).orElse(new Book());
    }


    public void deleteBook(Long bookId) {
        repo.deleteById(bookId);
    }

    public void deleteAllBooks() {
        repo.deleteAll();
    }

    public void updateBook(long bookId, Book book) {
        Book book1 = repo.findById(bookId).orElse(new Book());
        book1.setTitle(book.getTitle());
        book1.setAuthor(book.getAuthor());
        book1.setPublication(book.getPublication());
        book1.setPublicationYear(book.getPublicationYear());
        book1.setAvailableCopies(book.getAvailableCopies());
        repo.save(book1);
    }

    public void loadBooks() {
        List<Book> books = new ArrayList<>(Arrays.asList(
                new Book("Din-The Day", "Ananta Jalil", "Jali Comapny", 2022, 3),
                new Book("Netry-The Leader", "Ananta Jalil", "Jali Comapny", 2025, 20),
                new Book("The Body", "Mehrab", "Mehrab Co", 2010, 2)
        ));
        repo.saveAll(books);
    }
}
