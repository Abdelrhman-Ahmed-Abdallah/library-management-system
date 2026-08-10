package com.example.Library_Management_System.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class BorrowRecord {
    int borrowId;
    int bookId;
    String borrowerName;
    LocalDate borrowDate;
    LocalDate dueDate;
    LocalDate returnDate;
    BorrowStatus status;
}
