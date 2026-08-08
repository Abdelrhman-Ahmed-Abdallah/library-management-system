package com.example.Library_Management_System.service;

import com.example.Library_Management_System.model.Book;

import java.util.List;

public interface BookService {
    void  addBook(Book book);
    List<Book> getAllBook();
    void deleteBook(int id);
    Book getBookById (int id);
    void updateBook (int id ,Book book);
}
