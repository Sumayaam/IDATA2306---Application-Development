package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Folder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

/**
 * Repository interface for managing Folder entities.
 */
@Repository
public interface FolderRepository extends JpaRepository<Folder, Integer> {

  /**
   * Find folders by their name.
   *
   * @param name the name of the folder
   * @return a list of folders matching the given name
   */
  List<Folder> findByName(String name);

  /**
   * Find all folders created at a specific time.
   *
   * @param createdAt the creation time to search for
   * @return a list of folders created at the specified time
   */
  List<Folder> findByCreatedAt(LocalTime createdAt);

  /**
   * (Placeholder) Find all folders by user_id (once user association is set).
   *
   * @param userId the user ID to search for
   * @return a list of folders for the specified user
   */
  // List<Folder> findByUserId(int userId);
}
