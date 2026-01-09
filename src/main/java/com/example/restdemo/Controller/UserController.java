package com.example.restdemo.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.restdemo.Entity.User;
import com.example.restdemo.GlobalException.CustomExceptions.EmptyUserNameException;
import com.example.restdemo.GlobalException.CustomExceptions.NegativeAgeException;
import com.example.restdemo.GlobalException.CustomExceptions.NegativeSalaryException;
import com.example.restdemo.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new EmptyUserNameException(null);
        }
        if (user.getAge() < 0) {
            throw new NegativeAgeException(null);
        }
        if (user.getSalary().compareTo(BigDecimal.ZERO) < 0) {
            throw new NegativeSalaryException(null);
        }
        User createdUser = userService.createUser(user);
        return ResponseEntity.ok(createdUser);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        User user = userService.updateUser(id, updatedUser);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/users/query?sort={field}")
    public ResponseEntity<List<User>> getUsersSortedByField(@RequestParam String field) {
        List<User> users = userService.getAllUsers();
        if(field.equals("age")) {
            users.sort((userA, userB) -> userA.getAge().compareTo(userB.getAge()));
            return ResponseEntity.ok(users);
        } else if(field.equals("salary")) {
            users.sort((userA, userB) -> userA.getSalary().compareTo(userB.getSalary()));
            return ResponseEntity.ok(users);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @ExceptionHandler(NegativeSalaryException.class)
    public ResponseEntity<String> handleNegativeSalary(NegativeSalaryException ex) {
        return ResponseEntity.status(400).body("Salary cannot be negative.");
    }
}