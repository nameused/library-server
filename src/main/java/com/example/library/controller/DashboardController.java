package com.example.library.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.entity.User;
import com.example.library.service.BookService;
import com.example.library.service.BorrowRecordService;
import com.example.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "数据看板", description = "系统统计与概览接口")
public class DashboardController {

    @Autowired
    private UserService userService;
    @Autowired
    private BookService bookService;
    @Autowired
    private BorrowRecordService borrowRecordService;

    @GetMapping
    @Operation(summary = "系统概览", description = "获取用户、图书、借阅等统计信息")
    public Map<String, Object> overview() {
        Map<String, Object> m = new HashMap<>();
        long users = userService.count();
        long books = bookService.count();
        long borrowed = borrowRecordService.count(new QueryWrapper<BorrowRecord>().eq("status", "BORROWED"));
        m.put("users", users);
        m.put("books", books);
        m.put("borrowed", borrowed);
        return m;
    }
}
