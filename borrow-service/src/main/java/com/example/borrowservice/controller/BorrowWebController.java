package com.example.borrowservice.controller;

import com.example.borrowservice.model.Borrow;
import com.example.borrowservice.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BorrowWebController {

    @Autowired
    private BorrowService borrowService;

    @GetMapping("/borrows")
    public String listBorrows(Model model) {
        model.addAttribute("borrows", borrowService.findAll());
        return "borrows";
    }

    @GetMapping("/borrows/new")
    public String showBorrowForm(Model model) {
        model.addAttribute("borrow", new Borrow());
        return "borrow-form";
    }

    @PostMapping("/borrows")
    public String createBorrow(@ModelAttribute Borrow borrow, Model model) {
        // Kiểm tra userId và bookId có tồn tại không
        if (!borrowService.isUserExists(borrow.getUserId())) {
            model.addAttribute("errorMessage", "Người dùng ID " + borrow.getUserId() + " không tồn tại!");
            model.addAttribute("borrow", borrow);
            return "borrow-form";
        }
        if (!borrowService.isBookExists(borrow.getBookId())) {
            model.addAttribute("errorMessage", "Sách ID " + borrow.getBookId() + " không tồn tại!");
            model.addAttribute("borrow", borrow);
            return "borrow-form";
        }

        borrowService.save(borrow);
        return "redirect:/borrows";
    }
    

    @GetMapping("/borrows/delete/{id}")
    public String deleteBorrow(@PathVariable Long id) {
        borrowService.findById(id).ifPresent(b -> borrowService.deleteBorrow(id));
        return "redirect:/borrows";
    }
}