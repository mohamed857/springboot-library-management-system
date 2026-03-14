package com.example.LibrarySystem.controller;

import com.example.LibrarySystem.model.dto.book.BookRequest;
import com.example.LibrarySystem.model.dto.book.BookResponse;
import com.example.LibrarySystem.serice.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/library/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@RequestBody BookRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addBook(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id){
        return ResponseEntity.ok(service.getBookById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks(){
        return ResponseEntity.ok(service.getAllBooks());
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAvailableBooks(){
        return ResponseEntity.ok(service.getAvailableBooks());
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(@PathVariable Long authorId){
        return ResponseEntity.ok(service.getBooksByAuthor(authorId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable long id){
            service.deleteBookById(id);
            return new ResponseEntity<>("Book Deleted",HttpStatus.OK);
    }

    @GetMapping("/published-after")
    public ResponseEntity<List<BookResponse>> getBooksAfterYear(@RequestParam LocalDate year){
        return ResponseEntity.ok(service.getBooksAfterYear(year));
    }



}
