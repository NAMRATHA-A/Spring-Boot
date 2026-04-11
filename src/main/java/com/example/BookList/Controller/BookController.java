package com.example.BookList.Controller;

import com.example.BookList.Model.Book;
import com.example.BookList.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {
    public BookService getBookService() {
        return bookService;
    }
@Autowired
    public void setBookService(BookService bookService) {
        this.bookService = bookService;
    }

    private BookService bookService;

    @GetMapping("/books")
        public List<Book> getBooks(){
            return bookService.getAllBooks();
        }
}
