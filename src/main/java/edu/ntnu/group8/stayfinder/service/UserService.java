package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.UserDTO;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.repository.UserRepository;
import edu.ntnu.group8.stayfinder.security.AccessUserDetails;
import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

/**
 * Provides AccessUserDetails needed for authentication.
 * The code is based on the code from the course material by Girt.
 */
@Service
public class UserService implements UserDetailsService {
  private final Logger logger = LoggerFactory.getLogger(this.getClass());
  private static final int MIN_PASSWORD_LENGTH = 6;
  @Autowired
  UserRepository userRepository;


  /**
   * Load user by username, where email is used as username.
   *
   * @param email Email of the user
   * @return UserDetails object containing user information
   */
  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    Optional<User> user = userRepository.findByEmail(email);
    if (user.isPresent()) {
      return new AccessUserDetails(user.get());
    } else {
      throw new UsernameNotFoundException("User " + email + "not found");
    }
  }

  /**
   * Get the user which is authenticated for the current session.
   *
   * @return User object or null if no user has logged in
   */
  public User getSessionUser() {
    SecurityContext securityContext = SecurityContextHolder.getContext();
    Authentication authentication = securityContext.getAuthentication();
    String email = authentication.getName();
    return userRepository.findByEmail(email).orElse(null);
  }

  /**
   * Check if user with given email exists in the database (case-insensitive).
   *
   * @param email Email of the user to check
   * @return {@code True} if user exists, {@code false} otherwise
   */
  private boolean userExists(String email) {
    // Normalize email to lowercase before comparison to ensure case-insensitivity
    String normalizedEmail = email.toLowerCase();
    try {
      loadUserByUsername(normalizedEmail);
      return true;
    } catch (UsernameNotFoundException ex) {
      return false;
    }
  }


  /**
   * Try to create a new user, and do error handling.
   *
   * @param email    email of the new user
   * @param password Plaintext password of the new user
   * @throws IOException when creation of the user failed
   */
  public User tryCreateNewUser(String firstName, String lastName, String email, String password) {
    if (email == null || email.isEmpty()) {
      logger.error("Email can't be empty");
      throw new IllegalArgumentException("Email can't be empty");
    }
    if (userExists(email)) {
      logger.error("User with email {} already exists", email);
      throw new IllegalStateException("User already exists: " + email);
    }
    String passwordError = checkPasswordRequirements(password);
    if (passwordError != null) {
      logger.error(passwordError);
      throw new IllegalArgumentException(passwordError);
    }

    return createUser(firstName, lastName, email, password, "USER");
  }




  /**
   * Check if password matches the requirements. It must be at least 6 characters
   * long and contain at least one uppercase letter and one special character.
   *
   * @param password A password to check
   * @return null if all OK, error message on error
   */
  private String checkPasswordRequirements(String password) {
    String errorMessage = null;
    if (password == null || password.length() == 0) {
      errorMessage = "Password can't be empty";
    } else if (password.length() < MIN_PASSWORD_LENGTH) {
      errorMessage = "Password must be at least " + MIN_PASSWORD_LENGTH + " characters";
    } else if (!password.matches(".*[A-Z].*")) {
      errorMessage = "Password must contain at least one uppercase letter";
    } else if (!password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
      errorMessage = "Password must contain at least one special character";
    }
    return errorMessage;
  }


  /**
   * Create a new user in the database.
   *
   * @param email    Username of the new user
   * @param password Plaintext password of the new user
   */
  private User createUser(String firstName, String lastName, String email, String password,
                          String role) {
    User user = new User(firstName, lastName, email, createHash(password), role);
    userRepository.save(user);
    logger.info("User successfully saved: {}", email);
    return user;
  }

  /**
   * Change the password of a user.
   *
   * @param userId ID of the user
   * @param currentPassword Current password of the user
   * @param newPassword New password to set
   */
  public void changePassword(int userId, String currentPassword, String newPassword) {
    // Retrieve the user by their ID
    User user = userRepository.findById(userId)
      .orElseThrow(() -> new NoSuchElementException("User not found"));

    // Check if the current password is correct
    if (!BCrypt.checkpw(currentPassword, user.getPassword())) {
      logger.error("Incorrect current password for user ID {}", userId);
      throw new IllegalArgumentException("Incorrect current password");
    }

    // Validate the new password (e.g., length, special characters)
    String passwordError = checkPasswordRequirements(newPassword);
    if (passwordError != null) {
      throw new IllegalArgumentException(passwordError);
    }

    // Hash the new password
    String hashedPassword = createHash(newPassword);

    // Update the user's password
    user.setPassword(hashedPassword);
    userRepository.save(user);
    logger.info("User ID {} successfully updated their password", userId);
  }

  /**
   * Create a secure hash of a password.
   *
   * @param password Plaintext password
   * @return BCrypt hash, with random salt
   */
  private String createHash(String password) {
    return BCrypt.hashpw(password, BCrypt.gensalt());
  }

  /**
   * Delete a user by ID.
   *
   * @param userId ID of the user to delete
   */
  public void deleteUser(int userId) {
    User user =
      userRepository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found"));
    userRepository.delete(user);
    logger.info("User successfully deleted: {}", user.getEmail());
  }

  /**
   * Get all users and map them to UserDTOs
   *
   * @return List of UserDTO objects containing user information
   */
  public List<UserDTO> getAllUsers() {
    return userRepository.findAll().stream()
      .map(this::mapToDTO)
      .toList();
  }

  /**
   * Get a user by their ID and map it to a UserDTO
   *
   * @param userId ID of the user to retrieve
   * @return UserDTO object containing user information
   */
  public UserDTO getUserById(int userId) {
    User user = userRepository.findById(userId)
      .orElseThrow(() -> new NoSuchElementException("User not found"));

    return mapToDTO(user);
  }

  /**
   * Update the details (email, name) of a user.
   *
   * @param userId   ID of the user to update
   * @param firstName New first name for the user (optional)
   * @param lastName  New last name for the user (optional)
   * @param newEmail  New email address for the user (optional)
   */
  public void updateUserDetails(int userId, String firstName, String lastName, String newEmail) {
    User user = userRepository.findById(userId)
      .orElseThrow(() -> new NoSuchElementException("User not found with ID: " + userId));

    // Update email if provided
    if (newEmail != null) {
      updateUserEmail(userId, newEmail);  // Use existing method to validate and update email
    }

    // Update name if provided
    if (firstName != null || lastName != null) {
      updateUserName(userId, firstName, lastName);  // Use existing method to update name
    }

    logger.info("User details updated successfully for user ID {}", userId);
  }

  /**
   * Update the email of a user.
   *
   * @param userId   ID of the user to update
   * @param newEmail New email address for the user
   */
  private void updateUserEmail(int userId, String newEmail) {
    if (!isValidEmail(newEmail)) {
      throw new IllegalArgumentException("Invalid email format.");
    }

    if (userExists(newEmail)) {
      throw new IllegalStateException("Email is already in use.");
    }

    User user = userRepository.findById(userId)
      .orElseThrow(() -> new NoSuchElementException("User not found with ID: " + userId));

    user.setEmail(newEmail);
    userRepository.save(user);
    logger.info("User's email updated successfully: {}", newEmail);
  }

  /**
   * Update the name of a user.
   *
   * @param userId    the ID of the user to update
   * @param firstName the new first name (optional)
   * @param lastName  the new last name (optional)
   */
  private void updateUserName(int userId, String firstName, String lastName) {
    User user = userRepository.findById(userId)
      .orElseThrow(() -> new NoSuchElementException("User not found with ID: " + userId));

    boolean updated = false;

    if (firstName != null) {
      firstName = firstName.trim();
      if (firstName.isEmpty()) {
        throw new IllegalArgumentException("First name cannot be empty");
      }
      user.setFirstName(firstName);
      updated = true;
    }

    if (lastName != null) {
      lastName = lastName.trim();
      if (lastName.isEmpty()) {
        throw new IllegalArgumentException("Last name cannot be empty");
      }
      user.setLastName(lastName);
      updated = true;
    }

    if (!updated) {
      throw new IllegalArgumentException("No name data provided for update");
    }

    userRepository.save(user);
    logger.info("Updated name for user {} to '{} {}'", userId, user.getFirstName(), user.getLastName());
  }






  /**
   * Check if the given email is valid. For now, all emails work, but this can be
   * changed to a more sophisticated check later.
   *
   * @param email Email to check
   * @return {@code True} if valid, {@code false} otherwise
   */
  private boolean isValidEmail(String email) {
    return email != null && !email.trim().isEmpty() && email.contains("@");
  }



  /**
   * Map a User entity to a UserDTO.
   *
   * @param user User entity to map
   * @return Mapped UserDTO
   */
  private UserDTO mapToDTO(User user) {
    return new UserDTO(
      user.getId(),
      user.getFirstName(),
      user.getLastName(),
      user.getEmail(),
      user.getRole()
    );
  }

}