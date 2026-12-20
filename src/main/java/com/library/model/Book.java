package com.library.model;

import java.util.Objects;

public class Book {

    private final String isbn;
    private String title;
    private String author;
    private int publicationYear;
    private BookStatus status;

    public Book(String isbn,String title,String author,int publicationYear){
        this.isbn = requireNonBlank(isbn,"ISBN");
        this.title = requireNonBlank(title,"Title");
        this.author = requireNonBlank(author,"Author");
        validateYear(publicationYear);
        this.publicationYear = publicationYear;
        this.status = BookStatus.AVAILABLE;
    }

    public String getIsbn(){
        return isbn;
    }
    public String getTitle(){
        return title;
    }
   public String getAuthor(){
        return author;
   }
   public int getPublicationYear(){
        return publicationYear;
   }

   public BookStatus getStatus(){
        return status;
   }


   public void updateDetails(String title,String author,int publicationYear){
        this.title =requireNonBlank(title, "Title");
        this.author=requireNonBlank(author,"Author");
        validateYear(publicationYear);
        this.publicationYear=publicationYear;
    }

    public void markBorrowed(){
        if(status == BookStatus.BORROWED ){
            throw new IllegalStateException("Book is already borrowed" + isbn);
        }
        status =BookStatus.BORROWED;
    }

    public void markAvailable(){
        if(status == BookStatus.AVAILABLE){
            throw new IllegalStateException("Book is already available" +isbn);
        }
        status = BookStatus.AVAILABLE;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(!(o instanceof Book other)) return false;

        return Objects.equals(isbn,other.isbn);
    }
  @Override
  public int hashCode(){
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publicationYear=" + publicationYear +
                ", status=" + status +
                '}';
    }




    private String requireNonBlank(String value,String fieldName){
        if (value == null || value.isBlank() ){
            throw new IllegalArgumentException(fieldName +"must not be blank");
        }
        return value.trim();
    }

    private  void validateYear(int year){
        if(year < 0 || year > 2100){

            throw new IllegalArgumentException("Invalid publication year"+ year);
        }
    }



}
