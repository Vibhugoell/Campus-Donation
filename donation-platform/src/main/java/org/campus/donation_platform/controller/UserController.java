package org.campus.donation_platform.controller;

import org.campus.donation_platform.model.User;
import org.campus.donation_platform.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ Add new user (Register)
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    // ✅ Get all users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity.ok(userRepository.findAll());
    }

    // ✅ Simple Login Check
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user) {
        User dbUser = userRepository.findByEmail(user.getEmail()); // ✅ ab email milega
        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            if (dbUser.getRole().equals("ADMIN")) {
                return ResponseEntity.ok("Welcome Admin! You can approve NGO requests.");
            } else if (dbUser.getRole().equals("DONOR")) {
                return ResponseEntity.ok("Welcome Donor! You can list donations.");
            } else if (dbUser.getRole().equals("NGO")) {
                return ResponseEntity.ok("Welcome NGO! You can request donations.");
            }
        }
        return ResponseEntity.status(401).body("Invalid credentials!");
    }

}

