package org.example.webservice_uppgifter_lektion_5.controller;

import org.example.webservice_uppgifter_lektion_5.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    List<User> userList = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        return userList.stream()
                .filter(u -> u.id() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User newUser) {

        if (newUser.username() == null || newUser.username().isBlank()
                || newUser.password() == null || newUser.password().isBlank()) {
            return ResponseEntity.badRequest().body("Username och password får inte vara tomma");
        }

        User userWithId = new User(userList.size(), newUser.username(), newUser.password(), newUser.isEnabled());
        userList.add(userWithId);

        return ResponseEntity.status(HttpStatus.CREATED).body(userWithId);
    }
}
