package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.FolderDTO;
import edu.ntnu.group8.stayfinder.entity.Favorite;
import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.repository.FavoriteRepository;
import edu.ntnu.group8.stayfinder.repository.FolderRepository;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.dto.AddFavoriteDTO;
import edu.ntnu.group8.stayfinder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FolderFavoriteService {

  @Autowired
  private FolderRepository folderRepository;
  @Autowired
  private FavoriteRepository favoriteRepository;
  @Autowired
  private HotelRepository hotelRepository;
  @Autowired
  private UserRepository userRepository;


  public Folder createFolder(int userId, FolderDTO folderDTO) {
    User user = userRepository.findById(userId)
      .orElseThrow(() -> new IllegalArgumentException("User not found"));

    Folder folder = new Folder();
    folder.setUser(user);
    folder.setName(folderDTO.getFolderName());
    folder.setCreatedAt(LocalDateTime.now());

    return folderRepository.save(folder);
  }


  /**
   * Add a favorite to a folder.
   *
   * @param dto the DTO containing folderId and hotelId
   * @return the created Favorite entity
   */
  public Favorite addFavoriteToFolder(AddFavoriteDTO dto) {
    Folder folder = folderRepository.findById(dto.getFolderId())
      .orElseThrow(() -> new IllegalArgumentException("Folder not found"));

    Hotel hotel = hotelRepository.findById(dto.getHotelId())
      .orElseThrow(() -> new IllegalArgumentException("Hotel not found"));

    Favorite favorite = new Favorite();
    favorite.setFolder(folder);
    favorite.setHotel(hotel);
    favorite.setFavoritedAt(LocalDateTime.now());

    return favoriteRepository.save(favorite);
  }

  /**
   * Get all favorites in a folder.
   *
   * @param folderId the ID of the folder to retrieve favorites from
   * @return a list of Favorite entities in the specified folder
   */
  public List<Favorite> getFavoritesInFolder(int folderId) {
    return favoriteRepository.findByFolderId(folderId);
  }

  /**
   * Move a favorite to a new folder.
   *
   * @param favoriteId the ID of the favorite to move
   * @param newFolderId the ID of the new folder to move the favorite to
   * @return the updated Favorite entity
   */
  public Favorite moveFavoriteToNewFolder(int favoriteId, int newFolderId) {
    Favorite favorite = favoriteRepository.findById(favoriteId)
      .orElseThrow(() -> new IllegalArgumentException("Favorite not found"));

    Folder newFolder = folderRepository.findById(newFolderId)
      .orElseThrow(() -> new IllegalArgumentException("Folder not found"));

    favorite.setFolder(newFolder);
    return favoriteRepository.save(favorite);
  }

  /**
   * Delete a favorite.
   *
   * @param favoriteId the ID of the favorite to delete
   */
  public void deleteFavorite(int favoriteId) {
    favoriteRepository.deleteById(favoriteId);
  }

  /**
   * Delete a folder and all its favorites.
   *
   * @param folderId the ID of the folder to delete
   */
  public void deleteFolder(int folderId) {
    favoriteRepository.deleteByFolderId(folderId);
    folderRepository.deleteById(folderId);
  }
}
