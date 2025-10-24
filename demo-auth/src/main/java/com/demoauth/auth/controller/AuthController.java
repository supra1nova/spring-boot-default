package com.demoauth.auth.controller;

import com.demoauth.auth.model.LoginDto;
import com.demoauth.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @GetMapping({"", "/"})
    public String index() {
        return "redirect:/auth/login";
    }

    @GetMapping("/auth/login")
    public String login() {
        return "auth/login";
    }

    @PostMapping("/auth/login")
    public String loginProc(@ModelAttribute LoginDto loginDto, HttpServletRequest request) {
        boolean result = authService.processLogin(loginDto, request);
        if (result) {
            return "redirect:/bbs/list";
        }
        return "auth/login";
    }

    @GetMapping("/auth/logout")
    public String logoutProc(HttpSession session) {
        authService.processLogout(session);
        return "redirect:/auth/login";
    }
}
