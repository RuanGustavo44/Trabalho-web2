package com.demo.demo.controller;

import com.demo.demo.exception.UserNotFoundException;
import com.demo.demo.repository.UserRepository;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.demo.demo.services.UserService;
import com.demo.demo.dto.ApiError;
import com.demo.demo.model.User;

import java.util.List;
import java.util.Optional;

class UpdateUsernameRequest {
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    @GetMapping()
    public ResponseEntity<List<User>> findallUser() {
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }

    @PostMapping("")
    public ResponseEntity<Object> createUser(@Valid @RequestBody User user) {
        Optional<User> userexists = userRepository.findByUsername(user.getUsername());
        if (userexists.isPresent()) {
            String message = "Usuário com username: " + user.getUsername() + " já existe";
            ApiError errorResponse = new ApiError(HttpStatus.BAD_REQUEST.name(), message);
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        }

        User saveduser = userRepository.save(user);
        return new ResponseEntity<>(saveduser, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateUser(@PathVariable Long id, @RequestBody User userdata) {
        Optional<User> userOptional = Optional.ofNullable(userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("usuário não encontrado")));
        User user = userOptional.get();
        user.setUsername(userdata.getUsername());
        User update = userRepository.save(user);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-id/{id}")
    public ResponseEntity<Object> findUserById(@PathVariable Long id) {
        Optional<User> userexists = userRepository.findById(id);
        if (userexists.isPresent()) {
            return ResponseEntity.ok(userexists.get());
        } else {
            String errorMessage = "usuário com id: " + id + " não encontrado";
            ApiError errorResponse = new ApiError(HttpStatus.NOT_FOUND.name(), errorMessage);
            return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/by-username/{username}")
    public ResponseEntity<Object> findUserByUsername(@PathVariable String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            return ResponseEntity.ok(userOptional.get());
        } else {
            String errormensage = "usuario com username:" + username + "nâo econtrado";
            ApiError errorResponse = new ApiError(HttpStatus.NOT_FOUND.name(), errormensage);
            return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}/username") // Usando PATCH, pois é uma atualização parcial
    public ResponseEntity<User> updateUsername(@PathVariable Long id, @RequestBody UpdateUsernameRequest request) {
        User updatedUser = userService.updateUser(id, request.getUsername());
        return ResponseEntity.ok(updatedUser);
    }
}