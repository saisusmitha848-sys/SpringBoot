package com.example.demo.BookController;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class BookController {

    List<Book> books = new ArrayList<>();

    @GetMapping("/books")
    public List<Book> getBooks() {
        return books;
    }

    @GetMapping("/books/{id}")
    public Book getBook(@PathVariable int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    @GetMapping("/books/search")
    public List<Book> searchBook(@RequestParam String author) {
        List<Book> result = new ArrayList<>();

        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                result.add(b);
            }
        }
        return result;
    }

    @PostMapping("/books")
    public String addBook(@RequestBody Book b) {
        books.add(b);
        return "Book added successfully";
    }

    @PutMapping("/books/{id}")
    public String updateBook(@PathVariable int id,
                             @RequestBody Book newBook) {
        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(newBook.getTitle());
                b.setAuthor(newBook.getAuthor());
                b.setPrice(newBook.getPrice());

                return "Book updated successfully";
            }
        }
        return "Book not found";
    }

    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                books.remove(b);
                return "Book deleted successfully";
            }
        }
        return "Book not found";
    }
}
