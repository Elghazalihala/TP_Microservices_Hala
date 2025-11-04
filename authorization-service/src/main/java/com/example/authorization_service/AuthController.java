package com.example.authorization_service;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final Map<String, String> users = Map.of(
            "admin:1234", "ADMIN",
            "user:1234", "USER"
    );

    @PostMapping("/validate")
    public boolean validate(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        String role = credentials.get("role");

        String storedRole = users.get(username + ":" + password);
        return storedRole != null && storedRole.equalsIgnoreCase(role);
    }
    // 👇 Méthode pour tester depuis le navigateur
    @GetMapping("/validate")
    public String test(@RequestParam String username,
                       @RequestParam String password,
                       @RequestParam String role) {
        String storedRole = users.get(username + ":" + password);
        boolean valid = storedRole != null && storedRole.equalsIgnoreCase(role);
        return valid ? "✅ Authentifié (" + storedRole + ")" : "❌ Accès refusé";
    }

}
