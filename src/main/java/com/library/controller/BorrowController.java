package com.library.controller;

import com.library.model.Borrow;
import com.library.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @GetMapping
    public String test(){
        return "working";
    }

    @PostMapping
    public Borrow borrowBook(@RequestParam Long userId, @RequestParam Long bookId){
        return borrowService.borrowBook(userId,bookId);
    }

    @PutMapping
    public Borrow returnBook(@RequestParam Long userId , @RequestParam Long bookId){
        return borrowService.returnBook(userId, bookId);
    }

}
