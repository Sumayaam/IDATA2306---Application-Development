package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.FavoriteDTO;
import edu.ntnu.group8.stayfinder.dto.FolderDTO;
import edu.ntnu.group8.stayfinder.dto.HotelSummary;
import edu.ntnu.group8.stayfinder.dto.UpdateFolderNameDTO;
import edu.ntnu.group8.stayfinder.entity.Favorite;
import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.repository.FavoriteRepository;
import edu.ntnu.group8.stayfinder.repository.FolderRepository;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.dto.AddFavoriteDTO;
import edu.ntnu.group8.stayfinder.repository.UserRepository;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service class for managing folders and favorites.
 */
@Service
public class FolderFavoriteService {
  private FolderRepository folderRepository;
  private FavoriteRepository favoriteRepository;
  private HotelRepository hotelRepository;
  private UserRepository userRepository;
  private final Logger logger = LoggerFactory.getLogger(FolderFavoriteService.class);

  /**
   * Constructor for FolderFavoriteService.
   *
   * @param folderRepository the repository for folders
   * @param favoriteRepository the repository for favorites
   * @param hotelRepository the repository for hotels
   * @param userRepository the repository for users
   */
  public FolderFavoriteService(FolderRepository folderRepository, FavoriteRepository favoriteRepository,
      HotelRepository hotelRepository, UserRepository userRepository) {
    this.folderRepository = folderRepository;
    this.favoriteRepository = favoriteRepository;
    this.hotelRepository = hotelRepository;
    this.userRepository = userRepository;
  }

  /**
   * Creates a new folder for a user.
   *
   * @param dto the DTO containing folder name and user ID
   * @return the created Folder entity
   */
  public Folder createFolder(FolderDTO dto) {
    User user = userRepository.findById(dto.getUserId())
      .orElseThrow(() -> new IllegalArgumentException("User not found"));

    Folder folder = new Folder();
    folder.setUser(user);
    folder.setName(dto.getFolderName());
    folder.setCreatedAt(LocalDateTime.now());

    return folderRepository.save(folder);
  }

  /**
   * Add a favorite to a folder.
   *
   * @param dto the DTO containing folderId and hotelId
   * @return A FavoriteDTO object containing the favorite ID, favoritedAt timestamp, and HotelSummary
   */
  public FavoriteDTO addFavorite(AddFavoriteDTO dto) {
    Folder folder = folderRepository.findById(dto.getFolderId())
      .orElseThrow(() -> {
        logger.warn("Folder with ID {} not found", dto.getFolderId());
        return new IllegalArgumentException("Folder not found");
      });

    Hotel hotel = hotelRepository.findById(dto.getHotelId())
      .orElseThrow(() -> {
        logger.warn("Hotel with ID {} not found", dto.getHotelId());
        return new IllegalArgumentException("Hotel not found");
      });

    // Check if the hotel already exists in the folder
    boolean hotelExists = favoriteRepository.existsByFolderAndHotel(folder, hotel);
    if (hotelExists) {
      logger.warn("Hotel with ID {} is already in folder with ID {}", dto.getHotelId(), dto.getFolderId());
      throw new IllegalArgumentException("This hotel is already in the folder");
    }

    Favorite favorite = new Favorite();
    favorite.setFolder(folder);
    favorite.setHotel(hotel);
    favorite.setFavoritedAt(LocalDateTime.now());

    Favorite saved = favoriteRepository.save(favorite);

    HotelSummary hotelSummary = new HotelSummary(
      hotel.getId(),
      hotel.getName(),
      hotel.getCity(),
      hotel.getCountry(),
      hotel.getPhotoFolder()
    );

    return new FavoriteDTO(saved.getId(), saved.getFavoritedAt(), hotelSummary);
  }



  /**
   * Get all favorites in a folder.
   *
   * @param folderId the ID of the folder to retrieve favorites from
   * @return a list of HotelSummary objects representing the hotels in the folder
   */
  public List<FavoriteDTO> getFavoritesInFolder(int folderId) {
    Folder folder = folderRepository.findById(folderId)
      .orElseThrow(() -> new IllegalArgumentException("Folder not found"));

    List<Favorite> favorites = favoriteRepository.findByFolder(folder);

    return favorites.stream()
      .map(fav -> {
        Hotel hotel = fav.getHotel();
        HotelSummary hotelSummary = new HotelSummary(
          hotel.getId(),
          hotel.getName(),
          hotel.getCity(),
          hotel.getCountry(),
          hotel.getPhotoFolder()
        );
        return new FavoriteDTO(fav.getId(), fav.getFavoritedAt(), hotelSummary);
      })
      .collect(Collectors.toList());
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
    Favorite favorite = favoriteRepository.findById(favoriteId)
      .orElseThrow(() -> new IllegalArgumentException("Favorite not found"));

    favoriteRepository.delete(favorite);
  }

  /**
   * Delete a folder and all its favorites.
   *
   * @param folderId the ID of the folder to delete
   */
  public void deleteFolder(int folderId) {
    Folder folder = folderRepository.findById(folderId)
      .orElseThrow(() -> new IllegalArgumentException("Folder not found"));

    folderRepository.delete(folder); // Favorites will be deleted by DB cascade
  }

  /**
   * Update the name of a folder.
   *
   * @param dto the DTO containing the folder ID and new name
   * @return the updated Folder entity
   */
  public Folder updateFolderName(UpdateFolderNameDTO dto) {
    Folder folder = folderRepository.findById(dto.getFolderId())
      .orElseThrow(() -> new IllegalArgumentException("Folder not found"));

    folder.setName(dto.getNewName());
    return folderRepository.save(folder);
  }

  /**
   * Get all folders for a user.
   *
   * @param userId the ID of the user
   * @return a list of Folder entities
   */
  public List<Folder> getFoldersByUserId(int userId) {
    return folderRepository.findByUserId(userId);
  }

  /**
   * Get a folder by its ID.
   *
   * @param folderId the ID of the folder
   * @return the Folder entity
   */
  public Folder getFolderById(int folderId) {
    return folderRepository.findById(folderId)
      .orElseThrow(() -> new IllegalArgumentException("Folder not found"));
  }

  /**
   * Get a favorite by its ID.
   *
   * @param favoriteId the ID of the favorite
   * @return the Favorite entity
   */
  public Favorite getFavoriteById(int favoriteId) {
    return favoriteRepository.findById(favoriteId)
      .orElseThrow(() -> new IllegalArgumentException("Favorite not found"));
  }

}
