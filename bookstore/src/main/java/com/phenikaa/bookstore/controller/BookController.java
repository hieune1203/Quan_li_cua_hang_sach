package com.phenikaa.bookstore.controller;

import com.phenikaa.bookstore.model.Book;
import com.phenikaa.bookstore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // Hiển thị danh sách sách (Read)
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listBooks", bookRepository.findAll());
        return "index";
    }

    // Lưu sách mới (Create)
    @PostMapping("/saveBook")
    public String saveBook(@ModelAttribute("book") Book book) {
        try {
            // Bắt lỗi nghiệp vụ (Câu 6)
            if (book.getPrice() == null || book.getPrice() < 0) {
                return "redirect:/?error=price_invalid";
            }
            bookRepository.save(book);
            return "redirect:/";
        } catch (Exception e) {
            return "redirect:/?error=system_error";
        }
    }

    // Xóa sách (Delete)
    @GetMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable(value = "id") long id) {
        this.bookRepository.deleteById(id);
        return "redirect:/";
    }
}