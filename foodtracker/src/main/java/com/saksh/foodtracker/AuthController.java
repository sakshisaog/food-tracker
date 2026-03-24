package com.saksh.foodtracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public AuthController(UserRepository userRepository,
            BCryptPasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    //OPEN LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    //HOME → REDIRECT LOGIN
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    //LOGIN LOGIC
    @PostMapping("/login")
    public String login(@RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()) {

            User user = userOptional.get();

            if (encoder.matches(password, user.getPassword())) {

                session.setAttribute("userId", user.getId());

                return "redirect:/food";
            }
        }

        model.addAttribute("error", "Invalid Email or Password");
        return "login";
    }

    //SIGNUP PAGE
    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    //SIGNUP LOGIC
    @PostMapping("/signup")
    public String signup(@RequestParam String email,
            @RequestParam String password,
            Model model) {

        if (userRepository.existsByEmail(email)) {
            model.addAttribute("error", "User already exists");
            return "signup";
        }

        String hashedPassword = encoder.encode(password);

        User user = new User(email, hashedPassword);
        userRepository.save(user);

        return "redirect:/login";
    }

    //LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }

}