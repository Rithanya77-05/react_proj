
package com.example.dashboard;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;

@RestController
public class HelloController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/")
    public RedirectView home() {
        return new RedirectView("/hello");
    }

    @PostMapping("/register")
    public Map<String, String> register(
            @RequestBody UserRequest userRequest) {

        User user = new User();

        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());

        // Encrypt the password using BCrypt
        user.setPassword(
                passwordEncoder.encode(userRequest.getPassword())
        );

        // Save user details into MySQL
        userRepository.save(user);

        return Map.of(
                "message", "User registered successfully",
                "username", user.getUsername(),
                "email", user.getEmail()
        );
    }

    @PostMapping("/login")
    public Map<String, String> login(
            @RequestBody UserRequest userRequest) {

        User user = userRepository.findByEmail(
                userRequest.getEmail()
        );

        if (user == null) {
            return Map.of(
                    "message", "User not found"
            );
        }

        boolean passwordMatches = passwordEncoder.matches(
                userRequest.getPassword(),
                user.getPassword()
        );

        if (!passwordMatches) {
            return Map.of(
                    "message", "Invalid password"
            );
        }

        return Map.of(
                "message", "Login successful",
                "username", user.getUsername(),
                "email", user.getEmail()
        );
    }


    @GetMapping("/dashboard")
    public Map<String, String> dashboard() {
        return Map.of(
                "username", "student",
                "role", "USER",
                "message", "Welcome to your Dashboard"
        );
    }

    @GetMapping("/search")
    public Map<String, String> searchStudent(
            @RequestParam String name) {

        return Map.of(
                "studentName", name,
                "message", "Student found"
        );
    }

    @GetMapping("/student/{id}")
    public Map<String, String> getStudent(
            @PathVariable int id) {

        return Map.of(
                "studentId", String.valueOf(id),
                "name", "Student " + id,
                "message", "Student details retrieved"
        );
    }

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of(
                "message", "Welcome to our Login Dashboard Application",
                "appName", "Login Dashboard",
                "status", "success"
        );
    }
}
