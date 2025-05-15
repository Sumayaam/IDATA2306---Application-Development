package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.AddFavoriteDTO;
import edu.ntnu.group8.stayfinder.dto.FavoriteDTO;
import edu.ntnu.group8.stayfinder.dto.FolderDTO;
import edu.ntnu.group8.stayfinder.dto.UpdateFolderNameDTO;
import edu.ntnu.group8.stayfinder.entity.Favorite;
import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.security.AccessUserDetails;
import edu.ntnu.group8.stayfinder.service.FolderFavoriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Controller for managing folders and favorites. */
@RestController
@RequestMapping("/api/folders")
public class FolderFavoriteController {

  private static final Logger logger = LoggerFactory.getLogger(FolderFavoriteController.class);

  @Autowired private FolderFavoriteService folderFavoriteService;

  /**
   * Create a new folder.
   *
   * @param folderDto the folder data transfer object
   * @param userDetails the authenticated user details
   * @return the created folder
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
      summary = "Create a new folder",
      description = "Creates a new folder for the authenticated user.")
  @ApiResponses(
      value = {
        @ApiResponse(responseCode = "201", description = "Folder successfully created"),
        @ApiResponse(responseCode = "400", description = "Invalid input"),
        @ApiResponse(
          responseCode = "403",
          description = "Forbidden – user not authorized to create folder for another user")
    })
  @PostMapping
  public ResponseEntity<Folder> createFolder(
    @RequestBody FolderDTO folderDto, @AuthenticationPrincipal AccessUserDetails userDetails) {

    logger.info("Authenticated userId: {}", userDetails.getUserId());
    logger.info("DTO userId: {}", folderDto.getUserId());

    if (userDetails.getUserId() != folderDto.getUserId()) {
      throw new ResponseStatusException(
        HttpStatus.FORBIDDEN, "Cannot create folder for another user");
    }

    Folder createdFolder = folderFavoriteService.createFolder(folderDto);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdFolder);
  }

  /**
   * Get all folders for a user.
   *
   * @param userId the ID of the user
   * @param userDetails the authenticated user details
   * @return a list of folders for the user
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
    summary = "Get folders for a user",
    description = "Returns all folders for the authenticated user.")
  @ApiResponses(
    value = {
      @ApiResponse(responseCode = "200", description = "Folders retrieved"),
      @ApiResponse(responseCode = "403", description = "Access denied"),
      @ApiResponse(responseCode = "404", description = "No folders found")
    })
  @GetMapping("/user/{userId}")
  public ResponseEntity<List<Folder>> getFoldersForUser(
    @PathVariable int userId, @AuthenticationPrincipal AccessUserDetails userDetails) {

    if (userDetails.getUserId() != userId) {
      throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
    }

    List<Folder> folders = folderFavoriteService.getFoldersByUserId(userId);
    if (folders.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
    }
    return ResponseEntity.ok(folders);
  }

  /**
   * Update the name of a folder.
   *
   * @param dto the data transfer object containing the folder ID and new name
   * @param userDetails the authenticated user details
   * @return the updated folder
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
    summary = "Update folder name",
    description = "Updates the name of a folder owned by the authenticated user.")
  @ApiResponses(
    value = {
      @ApiResponse(responseCode = "200", description = "Folder name updated"),
      @ApiResponse(responseCode = "403", description = "Not your folder"),
      @ApiResponse(responseCode = "404", description = "Folder not found")
    })
  @PutMapping
  public ResponseEntity<Folder> updateFolderName(
    @RequestBody UpdateFolderNameDTO dto, @AuthenticationPrincipal AccessUserDetails userDetails) {

    validateFolderOwnership(dto.getFolderId(), userDetails.getUserId());
    Folder updatedFolder = folderFavoriteService.updateFolderName(dto);
    return ResponseEntity.ok(updatedFolder);
  }

  /**
   * Delete a folder.
   *
   * @param folderId the ID of the folder to delete
   * @param userDetails the authenticated user details
   * @return a response entity with no content
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
    summary = "Delete a folder",
    description = "Deletes a folder owned by the authenticated user.")
  @ApiResponses(
    value = {
      @ApiResponse(responseCode = "204", description = "Folder deleted"),
      @ApiResponse(responseCode = "403", description = "Not your folder"),
      @ApiResponse(responseCode = "404", description = "Folder not found")
    })
  @DeleteMapping("/{folderId}")
  public ResponseEntity<Void> deleteFolder(
    @PathVariable int folderId, @AuthenticationPrincipal AccessUserDetails userDetails) {

    validateFolderOwnership(folderId, userDetails.getUserId());
    folderFavoriteService.deleteFolder(folderId);
    return ResponseEntity.noContent().build();
  }

  /**
   * Add a hotel to favorites in a folder.
   *
   * @param folderId the ID of the folder
   * @param dto the data transfer object containing the hotel details
   * @param userDetails the authenticated user details
   * @return the created favorite or appropriate error response
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
    summary = "Add a hotel to favorites in a folder",
    description = "Adds a favorite hotel to the specified folder, owned by the authenticated user.")
  @ApiResponses(
    value = {
      @ApiResponse(responseCode = "200", description = "Hotel added to favorites"),
      @ApiResponse(responseCode = "400", description = "Hotel already in folder"),
      @ApiResponse(responseCode = "403", description = "Not your folder"),
      @ApiResponse(responseCode = "404", description = "Folder not found")
    })
  @PostMapping("/{folderId}/favorites")
  public ResponseEntity<?> addFavorite(
    @PathVariable int folderId,
    @RequestBody AddFavoriteDTO dto,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

    validateFolderOwnership(folderId, userDetails.getUserId());
    dto.setFolderId(folderId);

    try {
      FavoriteDTO favorite = folderFavoriteService.addFavorite(dto);
      return ResponseEntity.ok(favorite);
    } catch (IllegalArgumentException ex) {
      if (ex.getMessage().contains("already in the folder")) {
        Map<String, String> response = new HashMap<>();
        response.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
      }
      throw ex; // Re-throw other IllegalArgumentExceptions
    }
  }

  /**
   * Get all favorite hotels in a folder.
   *
   * @param folderId the ID of the folder
   * @param userDetails the authenticated user details
   * @return a list of favorite hotels in the folder
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
    summary = "Get favorite hotels in a folder",
    description = "Returns the list of favorite hotels in the specified folder.")
  @ApiResponses(
    value = {
      @ApiResponse(responseCode = "200", description = "Favorites retrieved"),
      @ApiResponse(responseCode = "403", description = "Not your folder"),
      @ApiResponse(responseCode = "404", description = "Folder not found")
    })
  @GetMapping("/{folderId}/favorites")
  public ResponseEntity<List<FavoriteDTO>> getFavoritesInFolder(
    @PathVariable int folderId, @AuthenticationPrincipal AccessUserDetails userDetails) {
    validateFolderOwnership(folderId, userDetails.getUserId());
    List<FavoriteDTO> favorites = folderFavoriteService.getFavoritesInFolder(folderId);
    return ResponseEntity.ok(favorites);
  }

  /**
   * Move a favorite hotel to a new folder.
   *
   * @param favoriteId the ID of the favorite hotel
   * @param dto the data transfer object containing the new folder ID
   * @param userDetails the authenticated user details
   * @return the updated favorite hotel
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
    summary = "Move a favorite to a new folder",
    description = "Moves a favorite hotel to a different folder, ensuring ownership.")
  @ApiResponses(
    value = {
      @ApiResponse(responseCode = "200", description = "Favorite moved"),
      @ApiResponse(responseCode = "403", description = "Not your favorite"),
      @ApiResponse(responseCode = "404", description = "Favorite not found")
    })
  @PutMapping("/favorites/{favoriteId}")
  public ResponseEntity<Favorite> moveFavoriteToNewFolder(
    @PathVariable int favoriteId,
    @RequestBody AddFavoriteDTO dto,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

    validateFavoriteOwnership(favoriteId, userDetails.getUserId());
    Favorite updatedFavorite =
      folderFavoriteService.moveFavoriteToNewFolder(favoriteId, dto.getFolderId());
    return ResponseEntity.ok(updatedFavorite);
  }

  /**
   * Delete a favorite hotel.
   *
   * @param favoriteId the ID of the favorite hotel
   * @param userDetails the authenticated user details
   * @return a response entity with no content
   */
  @SuppressWarnings("checkstyle:Indentation")
  @Operation(
    summary = "Delete a favorite",
    description = "Deletes a favorite hotel from the authenticated user's folder.")
  @ApiResponses(
    value = {
      @ApiResponse(responseCode = "204", description = "Favorite deleted"),
      @ApiResponse(responseCode = "403", description = "Not your favorite"),
      @ApiResponse(responseCode = "404", description = "Favorite not found")
    })
  @DeleteMapping("/favorites/{favoriteId}")
  public ResponseEntity<Void> deleteFavorite(
    @PathVariable int favoriteId, @AuthenticationPrincipal AccessUserDetails userDetails) {

    validateFavoriteOwnership(favoriteId, userDetails.getUserId());
    folderFavoriteService.deleteFavorite(favoriteId);
    return ResponseEntity.noContent().build();
  }

  /**
   * Validate folder ownership.
   *
   * @param folderId the ID of the folder
   * @param userId the ID of the user
   * @throws ResponseStatusException if the folder is not found or not owned by the user
   */
  private void validateFolderOwnership(int folderId, int userId) {
    Folder folder = folderFavoriteService.getFolderById(folderId);
    if (folder == null) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Folder not found");
    }
    if (folder.getUser().getId() != userId) {
      throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your folder");
    }
  }

  /**
   * Validate favorite ownership.
   *
   * @param favoriteId the ID of the favorite
   * @param userId the ID of the user
   * @throws ResponseStatusException if the favorite is not found or not owned by the user
   */
  private void validateFavoriteOwnership(int favoriteId, int userId) {
    Favorite favorite = folderFavoriteService.getFavoriteById(favoriteId);
    if (favorite == null) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Favorite not found");
    }
    if (favorite.getFolder().getUser().getId() != userId) {
      throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your favorite");
    }
  }
}