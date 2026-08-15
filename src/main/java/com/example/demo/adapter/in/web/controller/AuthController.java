package com.example.demo.adapter.in.web.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for handling login and home pages.
 */
@Controller
public class AuthController {

    /**
     * Login page endpoint.
     * Shows OAuth2 login options.
     */
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    /**
     * Home page endpoint (redirects to books).
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    /**
     * Books list page - requires authentication.
     */
    @GetMapping("/books")
    public String booksPage(Model model, @AuthenticationPrincipal OAuth2User principal) {
        if (principal != null) {
            model.addAttribute("userName", principal.getAttribute("name"));
            model.addAttribute("userEmail", principal.getAttribute("email"));
        }
        return "books";
    }
}