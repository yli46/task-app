package com.example.task_app;

import at.favre.lib.crypto.bcrypt.BCrypt;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private  final UserRepository userRepo;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(@Valid @RequestBody User user) {
        if(userRepo.findByUsername(user.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }
        user.setPassword(BCrypt.withDefaults().hashToString(12, user.getPassword().toCharArray()));
        userRepo.save(user);
        return Map.of("message", "注册成功");
    }
    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody User user) {
        User found = userRepo.findByUsername(user.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "用户名或密码错误"));
        boolean match = BCrypt.verifyer()
                .verify(user.getPassword().toCharArray(),found.getPassword()).verified;
        if(!match) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"用户名或密码错误");
        return Map.of("token",jwtUtil.generate(found.getUsername()));
    }
}
