package com.example.bookservice.controller;

import com.example.bookservice.model.Book;
import com.example.bookservice.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookWebController {

    @Autowired
    private BookService bookService;

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "books";
    }

    @GetMapping("/books/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-form";
    }

    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id: " + id));
        model.addAttribute("book", book);
        return "book-form";
    }

    @PostMapping("/books")
    public String saveBook(@ModelAttribute Book book, Model model) {
        // Kiểm tra ID: không null và > 0
        if (book.getId() == null || book.getId() <= 0) {
            model.addAttribute("errorMessage", "ID sách phải là số nguyên dương!");
            model.addAttribute("book", book); // Giữ lại dữ liệu đã nhập
            return "book-form";
        }
        bookService.save(book);
        return "redirect:/books";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id: " + id));
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}