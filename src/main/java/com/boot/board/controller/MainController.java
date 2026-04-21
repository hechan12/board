package com.boot.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class MainController {
	@GetMapping("/")
	public String main(Model model, HttpSession session) {

	    model.addAttribute("loginUser", session.getAttribute("loginUser"));

	    return "main";
	}
}
