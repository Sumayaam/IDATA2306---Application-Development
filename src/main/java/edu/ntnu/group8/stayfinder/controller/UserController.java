package edu.ntnu.group8.stayfinder.controller;


import edu.ntnu.group8.stayfinder.dto.PasswordChangeRequest;
import edu.ntnu.group8.stayfinder.dto.UpdateUserDetails;
import edu.ntnu.group8.stayfinder.dto.UserDTO;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.security.AccessUserDetails;
import edu.ntnu.group8.stayfinder.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import java.util.NoSuchElementException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.cors.PreFlightRequestHandler;

/**
 * Controller for handling user-related requests.
 */
@RestController
@RequestMapping("/api/users")

public class UserController {

  private final UserService userService;
  private static final Logger logger = LoggerFactory.getLogger(UserController.class);

  /**
   * Constructor for the UserController.
   *
   *
   * @param userService the service class for managing User entities
   */
  public UserController(UserService userService
                        ) {
    this.userService = userService;
  }

  /**
   * Create a new user.
   * @param user the user object containing user details
   *
   * @return ResponseEntity with success or error message
   */
  @Operation(summary = "Create a new user", description = "Creates a new user account.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "User created successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid user data"),
    @ApiResponse(responseCode = "409", description = "User already exists"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @PostMapping
  public ResponseEntity<String> createUser(@RequestBody User user) {
    try {
      userService.tryCreateNewUser(user.getFirstName(), user.getLastName(),
          user.getEmail(), user.getPassword());
      logger.info("Successfully created user with email {}", user.getEmail());
      return ResponseEntity.ok("User created successfully.");
    } catch (IllegalArgumentException e) {
      logger.error("Invalid input during user creation: {}", e.getMessage(), e);
      return ResponseEntity.badRequest().body(e.getMessage());
    } catch (IllegalStateException e) {
      logger.error("Conflict during user creation: {}", e.getMessage(), e);
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (Exception e) {
      logger.error("Unexpected error during user creation: {}", e.getMessage(), e);
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(

        "An error occurred while creating the user.");
    }
  }



  /**
   * Delete a user by ID.
   *
   * @param userId ID of the user to delete.
   * @return ResponseEntity with success or error message.
   */
  @Operation(summary = "Delete a user by ID",
      description = "Deletes a user by their ID. This can be done by an admin, "
        +
        "or by the user themselves if logged in (authenticated).")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "User deleted successfully"),
    @ApiResponse(responseCode = "403", description = "Access denied"),
    @ApiResponse(responseCode = "400", description = "Bad request")
  })
  @DeleteMapping("/{userId}")
  public ResponseEntity<String> deleteUser(
      @PathVariable int userId,
      @AuthenticationPrincipal AccessUserDetails userDetails) {

    // Allow if admin or if the user is deleting their own account
    if (!userDetails.hasRole("ADMIN") && userDetails.getUserId() != userId) {
      logger.warn("Unauthorized delete attempt: User {} tried to delete user {}",
          userDetails.getUserId(), userId);
      return ResponseEntity.status(HttpStatus.FORBIDDEN)
        .body("You are not authorized to delete this user.");
    }
    try {
      userService.deleteUser(userId);
      logger.info("User with ID {} deleted successfully by user {}", userId,
          userDetails.getUserId());
      return ResponseEntity.noContent().build();
    } catch (RuntimeException e) {
      logger.error("Error deleting user with ID {}: {}", userId, e.getMessage());
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }


  /**
   * Get all users.
   *
   * @return List of all users.
   */
  @Operation(summary = "ADMIN: Get all users", description = "Returns a list of all users.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully retrieved all users"),
    @ApiResponse(responseCode = "403", description = "Admin Only - Access denied")
  })
  @PreAuthorize("hasRole('ADMIN')")
  @GetMapping
  public ResponseEntity<List<UserDTO>> getAllUsers(
      @AuthenticationPrincipal AccessUserDetails userDetails) {

    logger.info("Admin user with ID {} requested all users", userDetails.getUserId());

    List<UserDTO> users = userService.getAllUsers();
    logger.debug("Fetched {} users from database", users.size());

    return ResponseEntity.ok(users);
  }


  /**
   * Get a user by ID.
   *
   * @param userId      the ID of the user to retrieve
   * @param userDetails the authenticated user's details
   * @return A UserDTO object containing user information
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(summary = "Get a user by ID", description = "Fetches user details by user ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "User retrieved successfully"),
    @ApiResponse(responseCode = "403", description = "Access denied"),
    @ApiResponse(responseCode = "404", description = "User not found")
  })
  @GetMapping("/{userId}")
  public ResponseEntity<UserDTO> getUserById(
    @PathVariable int userId,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

    boolean isAdmin = userDetails.getAuthorities().stream()
      .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

    if (!isAdmin && userDetails.getUserId() != userId) {
      logger.warn("Unauthorized access attempt: user {} tried to access user {}",
        userDetails.getUserId(), userId);
      return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    try {
      UserDTO user = userService.getUserById(userId);
      logger.info("User {} accessed user {}", userDetails.getUserId(), userId);
      return ResponseEntity.ok(user);
    } catch (RuntimeException e) {
      logger.error("User with ID {} not found: {}", userId, e.getMessage());
      return ResponseEntity.notFound().build();
    }
  }

  /**
   * Update the user's details (email, first name, last name).
   *
   * @param userId The ID of the user whose details are to be updated
   * @param userDetails The authenticated user's details
   * @param updateDTO The object containing the updated user details (name, email, etc.)
   * @return ResponseEntity with success or error message
   */
  @Operation(summary = "Update user details", description = "Update the user's first name, last name, and/or email address.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "User details updated successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid input data"),
    @ApiResponse(responseCode = "403", description = "Unauthorized to update this user"),
    @ApiResponse(responseCode = "404", description = "User not found"),
    @ApiResponse(responseCode = "409", description = "Email already exists"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @PutMapping("/{userId}/details")
  public ResponseEntity<String> updateUserDetails(
    @PathVariable int userId,
    @RequestBody UpdateUserDetails updateDTO,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

    boolean isAdmin = userDetails.hasRole("ADMIN");

    // Check if the user is authorized to update the details
    if (userDetails.getUserId() != userId && !isAdmin) {
      logger.warn("Unauthorized update attempt by user {}", userDetails.getUserId());
      return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Not authorized.");
    }

    try {
      // Update user details (name and/or email)
      userService.updateUserDetails(userId, updateDTO.getFirstName(), updateDTO.getLastName(), updateDTO.getEmail());

      return ResponseEntity.ok("User details updated successfully.");
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    } catch (IllegalStateException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (NoSuchElementException e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    } catch (RuntimeException e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong.");
    }
  }


    /**
     * Change the user's password.
     *
     * @param userId The ID of the user whose password is to be changed
     * @param passwordChangeRequest The object containing the current and new passwords
     * @param userDetails The authenticated user's details
     * @return ResponseEntity with success or error message
     */
  @Operation(summary = "Change user password", description = "Allows the user to change their password.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Password updated successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid password data"),
    @ApiResponse(responseCode = "403", description = "Unauthorized to change this password"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @PutMapping("/{userId}/password")
  public ResponseEntity<String> changePassword(
    @PathVariable int userId,
    @RequestBody PasswordChangeRequest passwordChangeRequest,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

    // Ensure the user is updating their own password or is an admin
    if (userDetails.getUserId() != userId) {
      logger.warn("User with ID {} attempted to update password of user with ID {} without authorization", userDetails.getUserId(), userId);
      return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You are not authorized to change this password.");
    }

    try {
      // Validate and update the password
      userService.changePassword(userId, passwordChangeRequest.getCurrentPassword(), passwordChangeRequest.getNewPassword());
      logger.info("User with ID {} changed their password", userId);
      return ResponseEntity.ok("Password updated successfully.");
    } catch (IllegalArgumentException e) {
      logger.error("Password update failed for user {}: {}", userId, e.getMessage());
      return ResponseEntity.badRequest().body(e.getMessage());
    } catch (Exception e) {
      logger.error("Unexpected error during password update for user {}: {}", userId, e.getMessage(), e);
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while updating the password.");
    }
  }




}

