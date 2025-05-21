package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.AuthenticationRequest;
import edu.ntnu.group8.stayfinder.dto.AuthenticationResponse;
import edu.ntnu.group8.stayfinder.dto.SignupDTO;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.security.JwtUtil;
import edu.ntnu.group8.stayfinder.service.UserService;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for handling authentication-related requests.
 */
@RestController
@RequestMapping("/api")

public class AuthenticationController {
  private AuthenticationManager authenticationManager;
  private UserService userService;
  private JwtUtil jwtUtil;
  private static final Logger logger = LoggerFactory.getLogger(AuthenticationController.class);

  /**
   * Constructor for AuthenticationController.
   *
   * @param authenticationManager The authentication manager for handling authentication
   * @param userService The user service for managing user-related operations
   * @param jwtUtil The JWT utility for generating and validating tokens
   */
  public AuthenticationController(AuthenticationManager authenticationManager,
    UserService userService, JwtUtil jwtUtil) {
    this.authenticationManager = authenticationManager;
    this.userService = userService;
    this.jwtUtil = jwtUtil;
  }

  /**
   * This method handles user authentication.
   *
   * @param authenticationRequest The request JSON object containing email and password
   * @return ResponseEntity with a JWT token if authentication is successful
   */
  @PostMapping("/authenticate")
  public ResponseEntity<?> authenticate(@RequestBody AuthenticationRequest authenticationRequest) {
    try {
      authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail(),
          authenticationRequest.getPassword()));
    } catch (BadCredentialsException e) {
      return new ResponseEntity<>("Invalid email or password", HttpStatus.UNAUTHORIZED);
    } catch (Exception e) {
      return new ResponseEntity<>("Authentication failed", HttpStatus.INTERNAL_SERVER_ERROR);

    }
    final UserDetails userDetails =
      userService.loadUserByUsername(authenticationRequest.getEmail());
    final String jwt = jwtUtil.generateToken(userDetails);

    return ResponseEntity.ok(new AuthenticationResponse(jwt));
  }

  /**
   * This method processes data received from the sign-up form (HTTP POST).
   *
   * @param signUpInfo The request JSON object containing user information
   * @return ResponseEntity with a message and status code
   * @throws IOException If an error occurs during user registration
   */
  @PostMapping("/signup")
  public ResponseEntity<Map<String, Object>> signUpUser(@RequestBody SignupDTO signUpInfo)
    throws IOException {
    User user = userService.tryCreateNewUser(signUpInfo.getFirstName(), signUpInfo.getLastName(),
      signUpInfo.getEmail(), signUpInfo.getPassword());

    int userId = user.getId();

    logger.info("User successfully registered: {}", signUpInfo.getEmail());

    Map<String, Object> response = new HashMap<>();
    response.put("message", "User successfully registered");
    response.put("userId", userId);

    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }


}

