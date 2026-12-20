package com.library.repository;

import com.library.model.Book;
import com.library.model.BookStatus;

import java.util.*;

public class BookRepository {

    private final HashMap<String, Book> booksbyIsbn = new HashMap<>();

    public void save(Book book){
        Objects.requireNonNull(book, "Book must not be null");
        booksbyIsbn.put(book.getIsbn(),book);
    }

    public Optional<Book> findByIsbn(String isbn){
        if(isbn ==null || isbn.isBlank()){
            return Optional.empty();

        }
        return Optional.ofNullable(booksbyIsbn.get(isbn.trim()));
    }

    public boolean existByIsbn(String isbn){
        return findByIsbn(isbn).isPresent();
    }

    public List<Book> findAll(){
        return Collections.unmodifiableList(new ArrayList<>(booksbyIsbn.values()));

    }

    public List<Book> findByStatus(BookStatus status){
        Objects.requireNonNull(status,"Status must not be null");
        List<Book> matches = new ArrayList<>();
        for (Book book : booksbyIsbn.values()){
            if(book.getStatus() == status){
                matches.add(book);
            }
        }
        return Collections.unmodifiableList(matches);
    }

    public boolean removebyIsbn(String isbn){
        if(isbn == null || isbn.isBlank()){
            return false;
        }
        return booksbyIsbn.remove(isbn.trim())!=null;
    }
}
