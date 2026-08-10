package com.example.Library_Management_System.model;
import lombok.Data;

@Data
public class Book {
    int id;
    String title;
    String author;
    String category;
    boolean available = true;
}
