package com.store.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.store.service.QnaService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class QnaController {

	
	   @Autowired
	    private QnaService qnaService;

	    @GetMapping("/chat")
	    public String showChatPage() {
	        return "ai/qnaChat"; // Thymeleaf HTML template name
	    }
	
    @PostMapping("/ask")
    public String askQuestion(@RequestParam("question") String question, HttpSession session, Model model) {
        String sessionId = session.getId();
        String answer = qnaService.getAnswer(sessionId, question);

        // Get list of previous user questions
        List<String> previousQuestions = qnaService.getUserQuestions(sessionId);

        model.addAttribute("question", question);
        model.addAttribute("answer", answer);
        model.addAttribute("previousQuestions", previousQuestions);
        return "ai/qnaChat";
    }
}
