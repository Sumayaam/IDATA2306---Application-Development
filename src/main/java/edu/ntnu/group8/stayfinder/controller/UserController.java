package edu.ntnu.group8.stayfinder.controller;


import edu.ntnu.group8.stayfinder.dto.UserDTO;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import java.io.IOException;
import java.util.List;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.cors.PreFlightRequestHandler;

@RestController
@RequestMapping("/api/users")

public class UserController {


    private UserService userService;

    /**
     * Constructor for the UserController
     *
     * @param userService the service class for managing User entities
     */
    public UserController(UserService userService, PreFlightRequestHandler preFlightRequestHandler,
                          PageableHandlerMethodArgumentResolver pageableResolver) {
        this.userService = userService;

    }

    @Operation( summary = "Create a new user")

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user) {
        try {
            userService.tryCreateNewUser(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPassword());
            return ResponseEntity.ok("User created successfully.");
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Delete a user by ID.
     *
     * @param userId ID of the user to delete.
     * @return ResponseEntity with success or error message.
     */
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a user by ID")
    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable int userId) {
        try {
            userService.deleteUser(userId);
            return ResponseEntity.ok("User deleted successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Get all users.
     *
     * @return List of all users.
     */
    @Operation(summary = "Get all users")
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * Get a user by ID.
     *
     * @param userId ID of the user to retrieve.
     * @return User object or error message.
     */
    @Operation(summary = "Get a user by ID")
    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable int userId) {
        try {
            UserDTO user = userService.getUserById(userId);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

