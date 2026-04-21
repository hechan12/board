package com.boot.board.controller;

import com.boot.board.model.Book;
import com.boot.board.service.BookService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/bookstore/insert")
    public String createForm() {
        return "book/form";
    }

    // 🔥 [추가] 파일 업로드 받기 위해 MultipartFile 파라미터 추가
    @PostMapping("/bookstore")
    public String insert(Book book,
                         @RequestParam(value = "file", required = false) MultipartFile file) {

        try {
            // 🔥 [추가] 파일이 있을 경우만 처리
            if (file != null && !file.isEmpty()) {

                String fileName = file.getOriginalFilename();
                String uploadPath = "C:/upload/book/"; // 🔥 [추가] 업로드 경로

                java.io.File dir = new java.io.File(uploadPath);
                if (!dir.exists()) dir.mkdirs(); // 🔥 [추가] 폴더 없으면 생성

                java.io.File saveFile = new java.io.File(uploadPath + fileName);
                file.transferTo(saveFile); // 🔥 [추가] 파일 저장

                book.setImageName(fileName);   // 🔥 [추가] DB 저장용 파일명
                book.setImagePath(uploadPath); // 🔥 [추가] 경로 저장
            }

            bookService.insert(book);

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 [추가] 에러 확인용
        }

        return "redirect:/bookstore";
    }

    @GetMapping("/bookstore")
    public String list(Model model) {

        List<Book> list = bookService.findAll();

        if (list == null) {
            list = java.util.Collections.emptyList();
        }

        model.addAttribute("list", list);
        model.addAttribute("page", 0);
        model.addAttribute("size", 12);

        return "book/list";
    }

    @GetMapping("/bookstore/detail/{id}")
    public String detail(@PathVariable("id") Long id, Model model) {

        Book book = bookService.findById(id);

        if (book == null) {
            return "redirect:/bookstore";
        }

        model.addAttribute("book", book);

        return "book/detail";
    }

    @GetMapping("/bookstore/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {

        Book book = bookService.findById(id);
        model.addAttribute("book", book);

        return "book/edit";
    }

    // 🔥 [추가] 수정에서도 파일 업로드 처리
    @PostMapping("/bookstore/update")
    public String update(Book book,
                         @RequestParam(value = "file", required = false) MultipartFile file) {

        try {
            if (file != null && !file.isEmpty()) {

                String fileName = file.getOriginalFilename();
                String uploadPath = "C:/upload/book/";

                java.io.File dir = new java.io.File(uploadPath);
                if (!dir.exists()) dir.mkdirs();

                java.io.File saveFile = new java.io.File(uploadPath + fileName);
                file.transferTo(saveFile);

                book.setImageName(fileName);   // 🔥 [추가]
                book.setImagePath(uploadPath); // 🔥 [추가]
            }

            bookService.update(book);

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 [추가]
        }

        return "redirect:/bookstore/detail/" + book.getBookId();
    }
}