    package com.example.knowledgeapp.controller;

    import com.example.knowledgeapp.model.User;
    import com.example.knowledgeapp.repository.UserRepository;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/auth")
    @CrossOrigin("*")
    public class AuthController {

        private final UserRepository repo;

        public AuthController(UserRepository repo) {
            this.repo = repo;
        }

        @PostMapping("/register")
        public User register(@RequestBody User user) {
            return repo.save(user);
        }

        @PostMapping("/login")
        public User login(@RequestBody User user) {

            User found = repo.findByUsername(user.getUsername());

            if (found != null && found.getPassword().equals(user.getPassword())) {
                return found;
            }

            throw new RuntimeException("Invalid credentials");
        }
    }