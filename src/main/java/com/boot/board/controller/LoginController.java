package com.boot.board.controller;

import com.boot.board.mapper.MemberMapper;
import com.boot.board.model.Member;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private MemberMapper memberMapper;

    // 로그인 페이지 이동
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    // 로그인 처리
    @PostMapping("/login")
    public String login(Member member, HttpSession session, Model model) {

        Member loginUser = memberMapper.login(member);

        if (loginUser == null) {
            model.addAttribute("msg", "아이디 또는 비밀번호 틀림");
            return "login";
        }

        session.setAttribute("loginUser", loginUser);

        return "redirect:/board/list"; // 👉 게시판 메인 이동 (유지해도 OK)
    }

    // 로그아웃
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate(); // 🔥 세션 삭제 (로그아웃 핵심)

        return "redirect:/login"; // 👉 로그인 페이지로 이동
    }
}