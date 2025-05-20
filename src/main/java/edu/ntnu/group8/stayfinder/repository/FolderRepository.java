package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Folder;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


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
   * Find folders by the user ID.
   *
   * @param userId the ID of the user
   * @return a list of folders associated with the given user ID
   */
  List<Folder> findByUserId(int userId);
}
