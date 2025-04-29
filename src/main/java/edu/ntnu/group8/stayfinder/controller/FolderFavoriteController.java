package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.FavoriteDTO;
import edu.ntnu.group8.stayfinder.dto.FolderDTO;
import edu.ntnu.group8.stayfinder.dto.HotelSummary;
import edu.ntnu.group8.stayfinder.entity.Favorite;
import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.service.FolderFavoriteService;
import edu.ntnu.group8.stayfinder.dto.AddFavoriteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/folders")
public class FolderFavoriteController {

  @Autowired
  private FolderFavoriteService folderFavoriteService;

  @PostMapping
  public ResponseEntity<Folder> createFolder(@RequestBody FolderDTO folderDTO) {
    Folder createdFolder = folderFavoriteService.createFolder(folderDTO.getUserId(), folderDTO);
    return ResponseEntity.ok(createdFolder);
  }

  /**
   * Add a new favorite to a folder
   * @param folderId the ID of the folder to which the favorite will be added
   * @param dto the DTO containing the hotel ID and other necessary information
   * @return the created Favorite entity
   */
  @PostMapping("/{folderId}/favorites")
  public ResponseEntity<FavoriteDTO> addFavorite(
    @PathVariable int folderId,
    @RequestBody AddFavoriteDTO dto
  ) {
    dto.setFolderId(folderId);
    FavoriteDTO favorite = folderFavoriteService.addFavorite(dto);
    return ResponseEntity.ok(favorite);
  }

  /**
   * Get all favorites in a specific folder
   *
   * @param folderId the ID of the folder to retrieve favorites from
   * @return a list of Favorite entities in the specified folder
   */
  @GetMapping("/{folderId}/favorites")
  public ResponseEntity<List<HotelSummary>> getFavoritesInFolder(@PathVariable int folderId) {
    List<HotelSummary> favorites = folderFavoriteService.getFavoritesInFolder(folderId);
    return ResponseEntity.ok(favorites);
  }

  /**
   * Move a favorite to a new folder
   *
   * @param favoriteId the ID of the favorite to move
   * @param dto the DTO containing the new folder ID
   * @return the updated Favorite entity
   */
  @PutMapping("/favorites/{favoriteId}")
  public ResponseEntity<Favorite> moveFavoriteToNewFolder(@PathVariable int favoriteId, @RequestBody AddFavoriteDTO dto) {
    Favorite updatedFavorite = folderFavoriteService.moveFavoriteToNewFolder(favoriteId, dto.getFolderId());
    return ResponseEntity.ok(updatedFavorite);
  }

  /**
   * Delete a specific favorite
   *
   * @param favoriteId the ID of the favorite to delete
   * @return a ResponseEntity indicating the result of the operation
   */
  @DeleteMapping("/favorites/{favoriteId}")
  public ResponseEntity<Void> deleteFavorite(@PathVariable int favoriteId) {
    folderFavoriteService.deleteFavorite(favoriteId);
    return ResponseEntity.noContent().build();
  }

  /**
   * Delete a folder and all its favorites
   *
   * @param folderId the ID of the folder to delete
   * @return a ResponseEntity indicating the result of the operation
   */
  @DeleteMapping("/{folderId}")
  public ResponseEntity<Void> deleteFolder(@PathVariable int folderId) {
    folderFavoriteService.deleteFolder(folderId);
    return ResponseEntity.noContent().build();
  }
}
