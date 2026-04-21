package com.boot.board.controller;

import com.boot.board.model.Board;
import com.boot.board.service.BoardService;
import com.boot.board.service.CommentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/board")
public class BoardController {

    private final BoardService service;
    private final CommentService commentService;

    public BoardController(BoardService service, CommentService commentService) {
        this.service = service;
        this.commentService = commentService;
    }

    // 📌 목록
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("boardList", service.findAll());
        return "list";
    }

    // 📌 글쓰기 폼
    @GetMapping("/new")
    public String form() {
        return "form";
    }

    // 📌 글쓰기
    @PostMapping("")
    public String insert(Board board, MultipartFile file) {
        service.insertWithFile(board, file);
        return "redirect:/board/list";
    }

    // 📌 상세
    @GetMapping("/detail/{board_no}")
    public String detail(@PathVariable("board_no") Long board_no,
                         Model model,
                         HttpSession session) {

        Board b = service.findById(board_no);

        if (b == null) {
            return "redirect:/board/list";
        }

        model.addAttribute("board", b);
        model.addAttribute("comments", commentService.findByBoardNo(board_no));
        model.addAttribute("loginUser", session.getAttribute("loginUser"));

        return "detail";
    }

    // =========================
    // ✏️ 수정 폼
    // =========================
    @GetMapping("/{board_no}/edit")
    public String editForm(@PathVariable("board_no") Long board_no,
                           Model model) {

        Board b = service.findById(board_no);

        if (b == null) {
            return "redirect:/board/list";
        }

        model.addAttribute("board", b);

        return "edit";
    }

    // =========================
    // ✏️ 수정 처리
    // =========================
    @PostMapping("/{board_no}/edit")
    public String edit(@PathVariable("board_no") Long board_no,
                       Board board, 
                       @RequestParam(value = "file", required = false) MultipartFile file) {

        board.setBoard_no(board_no);
        service.updateWithFile(board, file);

        return "redirect:/board/detail/" + board_no;
    }

    // =========================
    // 🗑 삭제
    // =========================
    @PostMapping("/{board_no}/delete")
    public String delete(@PathVariable("board_no") Long board_no) {

        service.delete(board_no);

        return "redirect:/board/list";
    }
}