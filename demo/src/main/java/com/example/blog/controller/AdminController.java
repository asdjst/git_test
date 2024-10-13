package com.example.blog.controller;

import com.example.blog.model.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    // 初始管理员账号和密码
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";
    @CrossOrigin(origins = "http://localhost:9000")
    @RequestMapping("/login1")
    public ResponseEntity<?> adminLogin( LoginRequest loginRequest) {
        System.out.println(loginRequest.getUsername());
        if (ADMIN_USERNAME.equals(loginRequest.getUsername()) && ADMIN_PASSWORD.equals(loginRequest.getPassword())) {
            return ResponseEntity.ok("管理员登录成功");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("管理员登录失败");
        }
    }
}
