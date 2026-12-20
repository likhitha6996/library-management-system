package com.library.search;

import com.library.model.Book;

import java.util.*;

public class TitleSearchStrategy implements SearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String query) {
        Objects.requireNonNull(books,"Books list must not be null");
        if(query == null || query.isBlank()){
            return Collections.emptyList();
        }

        String normalizedQuery = query.trim().toLowerCase(Locale.ROOT);
        List<Book> matches = new ArrayList<>();
        for (Book book : books){
            if(book != null && book.getTitle().toLowerCase(Locale.ROOT).contains(normalizedQuery)){
                matches.add(book);
            }
        }
        return Collections.unmodifiableList(matches);
    }

}
