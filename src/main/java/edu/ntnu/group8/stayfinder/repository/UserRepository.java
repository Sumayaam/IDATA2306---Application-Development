package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing User entities.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
  /**
   * Find a user by their username.
   *
   * @param username the username of the user
   * @return an Optional containing the user if found, or empty if not found
   */
  Optional<User> findByEmail(String username);


}
