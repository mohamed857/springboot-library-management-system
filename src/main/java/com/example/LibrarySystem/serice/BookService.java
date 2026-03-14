package com.example.LibrarySystem.serice;

import com.example.LibrarySystem.model.dto.book.BookRequest;
import com.example.LibrarySystem.model.dto.book.BookResponse;

import java.time.LocalDate;
import java.util.List;

public interface BookService {
    BookResponse addBook(BookRequest req);
    BookResponse getBookById(Long id);
    List<BookResponse> getAllBooks();
    void deleteBookById(Long id);
    List<BookResponse> getBooksAfterYear(LocalDate year);
    List<BookResponse> getBooksByAuthor(Long authorId);
    List<BookResponse> getAvailableBooks();
}
