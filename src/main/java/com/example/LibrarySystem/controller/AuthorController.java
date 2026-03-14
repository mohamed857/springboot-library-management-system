package com.example.LibrarySystem.controller;

import com.example.LibrarySystem.model.dto.author.AuthorRequest;
import com.example.LibrarySystem.model.dto.author.AuthorResponse;
import com.example.LibrarySystem.serice.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/library/authors")
public class AuthorController {
    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> addAuthor(@RequestBody AuthorRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addAuthor(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getAuthorById(@PathVariable Long id){
        return ResponseEntity.ok(service.getAuthorById(id));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getAuthorByName(@PathVariable String name){
        return ResponseEntity.ok(service.getAuthorByName(name));
    }

    @GetMapping("/getByBookId/{id}")
    public ResponseEntity<?> getAuthorByBookId(@PathVariable Long id){
        return ResponseEntity.ok(service.getAuthorByBookId(id));
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponse>> getAllAuthors(){
        return ResponseEntity.ok(service.getAllAuthors());
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAuthor(@PathVariable long id){
            service.deleteAuthor(id);
            return new ResponseEntity<>("Author Deleted",HttpStatus.OK);
    }




}
