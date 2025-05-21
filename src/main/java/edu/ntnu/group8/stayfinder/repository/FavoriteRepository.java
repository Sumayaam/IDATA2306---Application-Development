package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Favorite;
import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing favorites in the database.
 *
 */
@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {

  /**
   * Find all favorites associated with a specific folder ID.
   *
   * @param folderId the ID of the folder
   * @return a list of Favorite entities associated with the given folder ID
   */
  List<Favorite> findByFolderId(int folderId);

  /**
   * Delete all favorites associated with a specific folder ID.
   *
   * @param folderId the ID of the folder whose favorites should be deleted
   */
  void deleteByFolderId(int folderId);

  /**
   * Find all favorites associated with a specific folder.
   *
   * @param folder the Folder entity
   * @return a list of Favorite entities associated with the given folder
   */
  List<Favorite> findByFolder(Folder folder);

  /**
   * Check if a favorite exists by folder and hotel.
   *
   * @param folder the folder to check
   * @param hotel the hotel to check
   * @return true if the favorite exists, false otherwise
   */
  boolean existsByFolderAndHotel(Folder folder, Hotel hotel);
}
