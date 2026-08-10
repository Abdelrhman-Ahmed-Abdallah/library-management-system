package com.example.Library_Management_System.controller;


import com.example.Library_Management_System.model.BorrowRecord;
import com.example.Library_Management_System.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrows")
@RequiredArgsConstructor
public class BorrowController {
    private final BorrowService borrowService;



    @PostMapping
    public BorrowRecord borrowBook(@RequestBody BorrowRecord request){
       return borrowService.borrowBook(request.getBookId(),request.getBorrowerName());
    }


    @PutMapping("/{bookId}/return")
    public BorrowRecord returnBook(@PathVariable int bookId) {

        return borrowService.returnBook(bookId);
    }


}
