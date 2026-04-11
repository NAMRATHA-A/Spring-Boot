package com.example.BookList.Service;

import com.example.BookList.Model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class BookService {
   public static List<Book> books =new ArrayList<>();
    static {
        books.add(new Book(1,"CSE","Namratha"));
        books.add(new Book(2,"ISE","Vani"));
    }
    public List<Book> getAllBooks(){
        return books;
    }
}
