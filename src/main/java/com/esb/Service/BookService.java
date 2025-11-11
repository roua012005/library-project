package com.esb.Service;

import com.esb.Model.Book;
import com.esb.Model.BookStatus;
import com.esb.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // Add a book
    public Book addBook(Book book) {
        book.setStatus(BookStatus.AVAILABLE);  // Ensure default status
        return bookRepository.save(book);
    }

    // List all available books
    public List<Book> listAvailableBooks() {
        return bookRepository.findAll()
                .stream()
                .filter(book -> book.getStatus() == BookStatus.AVAILABLE)
                .collect(Collectors.toList());
    }

    // Find book by ID (needed for OrderController)
    public Book findBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
            existingBook.setTitle(updatedBook.getTitle());
            existingBook.setAuthor(updatedBook.getAuthor());
            existingBook.setPricePerDay(updatedBook.getPricePerDay());
            existingBook.setStatus(updatedBook.getStatus());
            return bookRepository.save(existingBook);
        }
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        bookRepository.delete(book);
    }

}
