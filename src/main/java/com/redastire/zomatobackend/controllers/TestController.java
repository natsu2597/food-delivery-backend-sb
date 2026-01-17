package com.redastire.zomatobackend.controllers;

import com.redastire.zomatobackend.services.UserServiceDetailsImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @Autowired
    private UserServiceDetailsImp userDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/test-password")
    public ResponseEntity<String> debugHash() {
        try {
            UserDetails user = userDetailsService.loadUserByUsername("test123");
            boolean matches = passwordEncoder.matches("password", user.getPassword());
            return ResponseEntity.ok(
                    "Hash from UserDetails: '" + user.getPassword() + "'\n" +
                            "Length: " + user.getPassword().length() + "\n" +
                            "Manual matches('password'): " + matches
            );
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("ERROR: " + e.getMessage());
        }
    }

    @GetMapping("/test-all")
    public String testCommonPasswords() {
        UserDetails user = userDetailsService.loadUserByUsername("test123");
        String[] common = {"password", "test123", "123456", "admin", "test", ""};

        for (String pwd : common) {
            boolean match = passwordEncoder.matches(pwd, user.getPassword());
            if (match) return "MATCH FOUND: '" + pwd + "'";
        }
        return "No common password match. Check registration data.";
    }

}
