package com.example.Library_Management_System.service;
import com.example.Library_Management_System.model.Book;
import com.example.Library_Management_System.model.BorrowRecord;
import com.example.Library_Management_System.model.BorrowStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService{
    private final BookService bookService;
    private List<BorrowRecord> borrowRecords= new ArrayList<>();




    @Override
    public BorrowRecord borrowBook(int bookId, String borrowerName) {
        Book book =bookService.getBookById(bookId);
        updateOverdueRecords();
        int overdueBooks=0;
        if (book == null) {
            throw new RuntimeException("Book not found");
        }
        if (!book.isAvailable()) {
            throw new RuntimeException("Book is not available");
        }
        int activeBorrowedBooks=0;
        for(BorrowRecord record:borrowRecords){
            if(record.getBorrowerName().equals(borrowerName)&&record.getStatus()== BorrowStatus.Borrowed){
                activeBorrowedBooks++;
            }
        }
        if(activeBorrowedBooks>=5){
            throw new RuntimeException("Borrow limit exceeded");

        }
        for (BorrowRecord record : borrowRecords) {

            if (record.getBorrowerName().equals(borrowerName)&& record.getStatus()==BorrowStatus.Overdue) {
                overdueBooks++;
            }
        }

        if (overdueBooks >= 3) {
            throw new RuntimeException("Borrowing blocked because you have 3 or more overdue books");
        }
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusDays(14);

        int borrowId = borrowRecords.size() + 1;

        BorrowRecord borrowRecord = new BorrowRecord(
                borrowId,
                bookId,
                borrowerName,
                borrowDate,
                dueDate,
                null,
                BorrowStatus.Borrowed
        );

        borrowRecords.add(borrowRecord);
        book.setAvailable(false);

        return borrowRecord;
    }

    @Override
    public BorrowRecord returnBook(int bookId) {
        Book book = bookService.getBookById(bookId);

        if (book==null){
            throw new RuntimeException("Book not found");
        }

        for (BorrowRecord record: borrowRecords){
            if (record.getBookId()==bookId&&record.getStatus()==BorrowStatus.Borrowed){
                record.setReturnDate(LocalDate.now());
                record.setStatus(BorrowStatus.Returned);
                book.setAvailable(true);
                return record;
            }
        }
        throw new RuntimeException("Book is not currently borrowed");
    }


    private void updateOverdueRecords() {

        for (BorrowRecord record : borrowRecords) {

            if (record.getStatus() == BorrowStatus.Borrowed
                    && LocalDate.now().isAfter(record.getDueDate())) {

                record.setStatus(BorrowStatus.Overdue);
            }
        }
    }
}
