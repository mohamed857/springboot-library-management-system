package com.example.LibrarySystem.serice.impl;

import com.example.LibrarySystem.model.dto.book.BookRequest;
import com.example.LibrarySystem.model.dto.book.BookResponse;
import com.example.LibrarySystem.model.entity.Author;
import com.example.LibrarySystem.model.entity.Book;
import com.example.LibrarySystem.repository.AuthorRepository;
import com.example.LibrarySystem.repository.BookRepository;
import com.example.LibrarySystem.serice.BookService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
@Service
public class BookServiceImpl implements BookService {
    private final AuthorRepository authorRepo;
    private final BookRepository bookRepo;

    public BookServiceImpl(AuthorRepository authorRepo, BookRepository bookRepo) {
        this.authorRepo = authorRepo;
        this.bookRepo = bookRepo;
    }

    @Override
    public BookResponse addBook(BookRequest req) {
        Author author = authorRepo.findById(req.authorId()).orElseThrow(()->new RuntimeException("Author not found"));

        Book book = Book.builder()
                .title(req.title())
                .publishYear(req.publishYear())
                .author(author)
                .available(true)
                .build();
       Book savedBook= bookRepo.save(book);

        return mapToBookResponse(savedBook);
    }

    @Override
    public BookResponse getBookById(Long id) {
        Book book =bookRepo.findById(id).orElseThrow(()->new RuntimeException("Book not found"));

        return mapToBookResponse(book);
    }

    @Override
    public List<BookResponse> getAllBooks() {

        return bookRepo.findAll()
                .stream().map(this::mapToBookResponse).toList();
    }

    @Override
    public void deleteBookById(Long id) {
        bookRepo.deleteById(id);
    }

    @Override
    public List<BookResponse> getBooksByAuthor(Long id){
        return bookRepo.findByAuthorId(id)
                .stream().map(this::mapToBookResponse).toList();
    }

    @Override
    public List<BookResponse> getAvailableBooks() {
        return bookRepo.findByAvailableTrue().stream().map(this::mapToBookResponse).toList();
    }

    @Override
    public List<BookResponse> getBooksAfterYear(LocalDate year) {

        return bookRepo.findByPublishYearAfter(year)
                .stream()
                .map(this::mapToBookResponse)
                .toList();
    }

    private BookResponse mapToBookResponse(Book book){
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor().getName(),
                book.getPublishYear(),
                book.isAvailable()
        );
    }
}
