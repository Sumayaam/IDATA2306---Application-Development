package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.repository.UserRepository;
import edu.ntnu.group8.stayfinder.security.AccessUserDetails;
import java.io.IOException;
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
   * @return
   * @throws UsernameNotFoundException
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
   * Check if user with given username exists in the database.
   *
   * @param username Username of the user to check, case-sensitive
   * @return True if user exists, false otherwise
   */
  private boolean userExists(String username) {
    try {
      loadUserByUsername(username);
      return true;
    } catch (UsernameNotFoundException ex) {
      return false;
    }
  }

  /**
   * Try to create a new user, and do errorhandling.
   *
   * @param email email of the new user
   * @param password Plaintext password of the new user
   * @throws IOException when creation of the user failed
   */
  public void tryCreateNewUser( String firstName, String lastName, String email, String password)
    throws IOException {
    if (email == null || email.isEmpty()) {
      logger.error("Username can't be empty");
      throw new IOException("Username can't be empty");
    }
    if (userExists(email)) {
      logger.error("Username already taken");
      throw new IOException("Username already taken");
    }
    String passwordError = checkPasswordRequirements(password);
    if (passwordError != null) {
      logger.error(passwordError);
      throw new IOException(passwordError);
    }
    createUser(firstName,lastName,email,password,"ROLE_USER");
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
   * @param email Username of the new user
   * @param password Plaintext password of the new user
   */
  private void createUser(String firstName, String lastName, String email, String password, String role) {
    Optional<User> userEmail = userRepository.findByEmail(email);
    if (userEmail.isPresent()) {
      String userRole = userEmail.get().getRole();
      if (userRole != null) {
        User user = new User( firstName, lastName, email, createHash(password), "ROLE_USER");
        user.addRole(userRole);
        userRepository.save(user);
      }
    } else {

      throw new UsernameNotFoundException("User " + email + " not found");
    }
    }

    /**
     * Create a secure hash of a password.
     *
     * @param password Plaintext password
     * @return BCrypt hash, with random salt
     */
    private String createHash (String password){
      return BCrypt.hashpw(password, BCrypt.gensalt());
    }
}