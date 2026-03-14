package com.example.LibrarySystem.model.dto.book;

import java.time.LocalDate;

public record BookResponse(
        Long id,
        String title,
        String authorName,
        LocalDate publishYear,
        boolean available
) {
}
