package com.ostad.library.service;

import com.ostad.library.dto.PublicationSummaryDTO;
import com.ostad.library.model.Book;
import com.ostad.library.model.Genre;
import com.ostad.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    public Book addBook(Book book) {
        book.setEntrydate(LocalDate.parse(LocalDate.now().toString()));
        return bookRepository.save(book);
    }


    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id);
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPublication(updatedBook.getPublication());
        existingBook.setPublicationYear(updatedBook.getPublicationYear());
        existingBook.setAvailableCopies(updatedBook.getAvailableCopies());
        existingBook.setGenre(updatedBook.getGenre());
        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Book> getBooksByAuthor(String authorName) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .collect(Collectors.toList());
    }

    public List<Book> getBooksByGenre(Genre genre) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getGenre() == genre)
                .collect(Collectors.toList());
    }


    public List<Book> getBooksByPublication(String publication) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getPublication().equalsIgnoreCase(publication))
                .collect(Collectors.toList());
    }


    public PublicationSummaryDTO getPublicationSummary(String publication) {
        List<Book> publicationBooks = getBooksByPublication(publication);

        long totalBooks = publicationBooks.size();

        int totalAvailableCopies = publicationBooks.stream()
                .mapToInt(Book::getAvailableCopies)
                .sum();

        return new PublicationSummaryDTO(totalBooks, totalAvailableCopies);
    }
}
