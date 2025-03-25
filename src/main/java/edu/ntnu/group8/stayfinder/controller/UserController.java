package edu.ntnu.group8.stayfinder.controller;


import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")

public class UserController {

    private UserService userService;

    /**
     * Constructor for the UserController
     *
     * @param userService the service class for managing User entities
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }




}
