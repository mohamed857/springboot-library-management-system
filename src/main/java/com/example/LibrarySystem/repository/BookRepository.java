package com.example.LibrarySystem.repository;

import com.example.LibrarySystem.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
    List<Book> findByAuthorId(Long authorId);
    List<Book> findByPublishYearAfter(LocalDate year);
    List<Book> findByAvailableTrue();

}
