package com.example.Library_Management_System.service;
import com.example.Library_Management_System.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class BookServiceImpl implements BookService{
    private List<Book> books=new ArrayList<>();

    @Override
    public void addBook(Book book) {books.add(book);}

    @Override
    public List<Book> getAllBook() {return books;}

    @Override
    public void deleteBook(int id) {
       Book book=getBookById(id);
       if(book != null){
           books.remove(book);
       }
    }

    @Override
    public Book getBookById(int id) {
       for(Book book: books){
           if (book.getId()==id){
               return book;
           }
       }
        return null;
    }

    @Override
    public void updateBook(int id, Book book) {
    Book exitBook=getBookById(id);
    if(exitBook!=null){
        exitBook.setTitle(book.getTitle());
        exitBook.setCategory(book.getCategory());
        exitBook.setAuthor(book.getAuthor());

    }
    }


}
