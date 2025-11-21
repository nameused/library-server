package com.example.library.controller;

import com.example.library.entity.Book;
import com.example.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "图书管理", description = "图书的增删改查接口")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    @Operation(summary = "获取所有图书", description = "返回所有图书列表")
    public List<Book> list() {
        return bookService.list();
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取指定图书", description = "根据ID获取图书详情")
    public Book get(@PathVariable Long id) {
        return bookService.getById(id);
    }

    @PostMapping
    @Operation(summary = "新增图书", description = "添加一本新图书")
    public boolean create(@RequestBody Book book) {
        if (book.getAvailableCount() == null) book.setAvailableCount(book.getTotalCount());
        return bookService.save(book);
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新图书", description = "根据ID更新图书信息")
    public boolean update(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        return bookService.updateById(book);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除图书", description = "根据ID删除图书")
    public boolean delete(@PathVariable Long id) {
        return bookService.removeById(id);
    }
}
