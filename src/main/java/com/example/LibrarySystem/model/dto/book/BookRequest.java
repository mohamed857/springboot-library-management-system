package com.example.LibrarySystem.model.dto.book;

import java.time.LocalDate;

public record BookRequest(
        String title,
        Long authorId,
        LocalDate publishYear
) {
}
