package com.example.LibrarySystem.serice;

import com.example.LibrarySystem.model.dto.author.AuthorRequest;
import com.example.LibrarySystem.model.dto.author.AuthorResponse;

import java.util.List;

public interface AuthorService {
    AuthorResponse addAuthor(AuthorRequest req);
    AuthorResponse getAuthorById(Long id);
    AuthorResponse getAuthorByName(String name);
    AuthorResponse getAuthorByBookId(Long id);
    List<AuthorResponse> getAllAuthors();
    void deleteAuthor(Long id);


}
