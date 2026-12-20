package com.library.search;

import com.library.model.Book;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class IsbnSearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String query) {
        Objects.requireNonNull(books, "Books list must not be null");
        if (query == null || query.isBlank()) {
            return Collections.emptyList();
        }

        String normalizedQuery = query.trim();
        List<Book> matches = new ArrayList<>();

        for (Book book : books) {
            if (book != null && book.getIsbn().equals(normalizedQuery)) {
                matches.add(book);
            }
        }

        return Collections.unmodifiableList(matches);
    }
}