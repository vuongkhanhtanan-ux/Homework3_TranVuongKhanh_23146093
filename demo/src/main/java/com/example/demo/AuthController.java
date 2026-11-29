package com.example.demo;

import com.example.demo.user;
import com.example.demo.userrepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final userrepository userRepository;

    public AuthController(userrepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. TRANG CHỦ
    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        user currentUser = (user) session.getAttribute("loggedInUser");
        model.addAttribute("user", currentUser);
        return "index";
    }

    // 2. CHỨC NĂNG ĐĂNG KÝ
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute user user, Model model) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            model.addAttribute("error", "Tên đăng nhập đã tồn tại!");
            return "register";
        }
        userRepository.save(user);
        return "redirect:/login?registered=true";
    }

    // 3. CHỨC NĂNG ĐĂNG NHẬP
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String username,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {
        user user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedInUser", user); // Lưu thông tin vào Session
            return "redirect:/";
        }
        model.addAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
        return "login";
    }

    // 4. CHỨC NĂNG ĐĂNG XUẤT
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Xóa toàn bộ Session
        return "redirect:/login?logout=true";
    }
}

