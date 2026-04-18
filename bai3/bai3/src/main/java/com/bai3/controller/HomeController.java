package com.bai3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


//nên dùng Cookie
//không dùng Session vì: session lưu ở server, mất khi đóng trình duyệt, không đáp ứng yêu cầu “nhớ 30 ngày”
@Controller
public class HomeController {
    @GetMapping("/")
    public String homePage(@CookieValue(value = "theme", defaultValue = "light") String theme, Model model) {
        model.addAttribute("theme", theme);
        return "home-page";
    }

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(60 * 60 * 24 * 30);
        // chống XSS
        //JavaScript ko đọc được cookie, chặn XSS
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
        return "redirect:/";
    }
}