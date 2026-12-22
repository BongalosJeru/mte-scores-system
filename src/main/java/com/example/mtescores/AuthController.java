package com.example.mtescores;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;

@Controller
public class AuthController {

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;

    public AuthController(DataSource dataSource, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@RequestParam String username,
                                  @RequestParam String password,
                                  Model model) {
        // encrypt password
        String encodedPassword = passwordEncoder.encode(password);

        try {
            // Insert user
            jdbcTemplate.update("INSERT INTO users (username, password, enabled) VALUES (?, ?, ?)",
                    username, encodedPassword, true);

            // Assign default role
            jdbcTemplate.update("INSERT INTO authorities (username, authority) VALUES (?, ?)",
                    username, "ROLE_ADMIN");

            return "redirect:/login?registered"; // success redirect
        } catch (Exception e) {
            model.addAttribute("error", "Username already exists!");
            return "register";
        }
    }
}
