package com.example.LibrarySystem.serice.impl;

import com.example.LibrarySystem.model.dto.author.AuthorRequest;
import com.example.LibrarySystem.model.dto.author.AuthorResponse;
import com.example.LibrarySystem.model.entity.Author;
import com.example.LibrarySystem.model.entity.Book;
import com.example.LibrarySystem.repository.AuthorRepository;
import com.example.LibrarySystem.repository.BookRepository;
import com.example.LibrarySystem.serice.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepo;
    private final BookRepository bookRepo;

    public AuthorServiceImpl(AuthorRepository authorRepo,BookRepository bookRepo)
    {
        this.authorRepo = authorRepo;
        this.bookRepo = bookRepo;
    }

    @Override
    public AuthorResponse addAuthor(AuthorRequest req) {
        Author author = Author.builder().name(req.name()).build();
        Author savedAuthor = authorRepo.save(author);
        return mapToAuthorResponse(savedAuthor);
    }

    @Override
    public AuthorResponse getAuthorById(Long id) {
        Author author = authorRepo.findById(id).orElseThrow(()->new RuntimeException("Author not found"));
        return mapToAuthorResponse(author);
    }

    @Override
    public AuthorResponse getAuthorByName(String name) {
        Author author = authorRepo.findByName(name).orElseThrow(()->new RuntimeException("Author not found"));
        return mapToAuthorResponse(author);
    }

    @Override
    public AuthorResponse getAuthorByBookId(Long id) {
        Book book = bookRepo.findById(id).orElseThrow(()->new RuntimeException("Book not found"));
        Author author = book.getAuthor();
        return mapToAuthorResponse(author);
    }

    @Override
    public List<AuthorResponse> getAllAuthors() {
        return authorRepo.findAll().stream()
                .map(this::mapToAuthorResponse).toList();
    }

    @Override
    public void deleteAuthor(Long id) {
        authorRepo.deleteById(id);
    }
    private AuthorResponse mapToAuthorResponse(Author author){
        return new AuthorResponse(author.getId(), author.getName());
    }
}
