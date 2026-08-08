package com.example.Library_Management_System.controller;
import com.example.Library_Management_System.model.Book;
import com.example.Library_Management_System.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

private final BookService bookService;



@GetMapping
public List<Book> getAllBooks(){
    return bookService.getAllBook();
}

@GetMapping("/{id}")
    public Book getBookById(@PathVariable int id){
    return bookService.getBookById(id);
    }

@PostMapping
public void addBook(@RequestBody Book book){
    bookService.addBook(book);
}

@DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable int id){
    bookService.deleteBook(id);
}

@PutMapping("/{id}")
    public void updateBook(@PathVariable int id,@RequestBody Book book){
    bookService.updateBook(id,book);
}
}
