package com.example.Library_Management_System.service;

import com.example.Library_Management_System.model.BorrowRecord;

public interface BorrowService {
     BorrowRecord borrowBook(int bookId,String borrowerName);
     BorrowRecord returnBook(int bookId);

}
