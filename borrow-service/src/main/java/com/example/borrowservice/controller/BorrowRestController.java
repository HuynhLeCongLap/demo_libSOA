package com.example.borrowservice.controller;

import com.example.borrowservice.model.Borrow;
import com.example.borrowservice.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowRestController {

    @Autowired
    private BorrowService borrowService;

    @GetMapping
    public List<Borrow> getAllBorrows() {
        return borrowService.findAll();
    }

    @PostMapping
    public Borrow createBorrow(@RequestBody Borrow borrow) {
        // (Có thể thêm validate ở đây nếu cần)
        return borrowService.save(borrow);
    }
    
}