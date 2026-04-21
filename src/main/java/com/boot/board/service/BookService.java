package com.boot.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boot.board.mapper.BookMapper;
import com.boot.board.model.Book;

@Service
public class BookService {

    @Autowired
    private BookMapper bookMapper;

    // =========================
    // 📌 조회 (READ)
    // =========================

    // 전체 목록
    public List<Book> findAll() {
        return bookMapper.findAll();
    }

    // 상세 조회
    public Book findById(Long id) {
        return bookMapper.findById(id);
    }

    // 제목 검색
    public List<Book> findByTitle(String keyword) {
        if (keyword == null) keyword = "";
        return bookMapper.findByTitle(keyword);
    }

    // 작성자 검색
    public List<Book> findByWriter(String writer) {
        return bookMapper.findByWriter(writer);
    }

    // =========================
    // 📌 등록 (CREATE)
    // =========================

    public void insert(Book book) {
        bookMapper.insert(book);
    }

    // =========================
    // 📌 수정 (UPDATE)
    // =========================

    public void update(Book book) {
        bookMapper.update(book);
    }

    // =========================
    // 📌 삭제 (DELETE)
    // =========================

    public void delete(Long id) {
        bookMapper.delete(id);
    }
}