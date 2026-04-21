package com.boot.board.controller;

import com.boot.board.model.Comment;
import com.boot.board.model.Member;
import com.boot.board.service.CommentService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/board")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // 댓글작성
    @PostMapping("/{board_no}/comment")
    public String addComment(@PathVariable("board_no") Long board_no,
                             @RequestParam("content") String content,
                             HttpSession session) {

        Member loginUser = (Member) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        Comment c = new Comment();
        c.setBoard_no(board_no);
        c.setContent(content);
        c.setWriter(loginUser.getMemname());

        commentService.insert(c);

        // 🔥 수정: 상세페이지로 통일
        return "redirect:/board/detail/" + board_no;
    }

    // 댓글삭제
    @PostMapping("/{board_no}/comment/{comment_id}/delete")
    public String deleteComment(@PathVariable("board_no") Long board_no,
                                @PathVariable("comment_id") Long comment_id,
                                HttpSession session) {

        Member loginUser = (Member) session.getAttribute("loginUser");

        if (loginUser == null) {
            return "redirect:/login";
        }

        Comment c = commentService.findById(comment_id);

        if (!c.getWriter().equals(loginUser.getMemname())) {
            return "redirect:/board/detail/" + board_no;
        }

        commentService.delete(comment_id);

        // 🔥 수정: 상세페이지로 통일
        return "redirect:/board/detail/" + board_no;
    }

    // 댓글수정
    @PostMapping("/{board_no}/comment/{comment_id}/update")
    public String updateInline(@PathVariable Long board_no,
                               @PathVariable Long comment_id,
                               @RequestParam String content,
                               HttpSession session) {

        Member loginUser = (Member) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/login";
        }

        Comment c = commentService.findById(comment_id);

        if (!c.getWriter().equals(loginUser.getMemname())) {
            return "redirect:/board/detail/" + board_no;
        }

        commentService.updateComment(comment_id, content);

        // 🔥 수정: 상세페이지로 통일
        return "redirect:/board/detail/" + board_no;
    }
}