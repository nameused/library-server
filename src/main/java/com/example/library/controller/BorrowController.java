package com.example.library.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.entity.User;
import com.example.library.service.BookService;
import com.example.library.service.BorrowRecordService;
import com.example.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    @Autowired
    private UserService userService;

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<BorrowRecord> list() {
        return borrowRecordService.list();
    }

    @PostMapping("/borrow")
    public BorrowRecord borrow(@RequestBody BorrowRecord req) {
        User user = userService.getById(req.getUserId());
        Book book = bookService.getById(req.getBookId());
        if (user == null || book == null) throw new RuntimeException("用户或图书不存在");
        if (book.getAvailableCount() == null || book.getAvailableCount() <= 0) throw new RuntimeException("无可借副本");
        book.setAvailableCount(book.getAvailableCount() - 1);
        bookService.updateById(book);
        req.setBorrowTime(LocalDateTime.now());
        req.setStatus("BORROWED");
        borrowRecordService.save(req);
        return req;
    }

    @PostMapping("/return/{id}")
    public BorrowRecord returnBook(@PathVariable Long id) {
        BorrowRecord rec = borrowRecordService.getById(id);
        if (rec == null) throw new RuntimeException("借阅记录不存在");
        if ("RETURNED".equals(rec.getStatus())) throw new RuntimeException("已归还");
        rec.setReturnTime(LocalDateTime.now());
        rec.setStatus("RETURNED");
        borrowRecordService.updateById(rec);
        Book book = bookService.getById(rec.getBookId());
        book.setAvailableCount((book.getAvailableCount() == null ? 0 : book.getAvailableCount()) + 1);
        bookService.updateById(book);
        return rec;
    }
}
