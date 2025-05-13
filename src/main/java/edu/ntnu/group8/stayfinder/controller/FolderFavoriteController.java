package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.*;
import edu.ntnu.group8.stayfinder.entity.Favorite;
import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.security.AccessUserDetails;
import edu.ntnu.group8.stayfinder.service.FolderFavoriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@RestController
@RequestMapping("/api/folders")
public class FolderFavoriteController {

  private static final Logger logger = LoggerFactory.getLogger(FolderFavoriteController.class);

  @Autowired
  private FolderFavoriteService folderFavoriteService;

  /**
   * Create a new folder.
   *
   * @param folderDTO the folder data transfer object
   * @param userDetails the authenticated user details
   * @return the created folder
   */
  @Operation(
    summary = "Create a new folder",
    description = "Creates a new folder for the authenticated user."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Folder successfully created"),
    @ApiResponse(responseCode = "400", description = "Invalid input"),
    @ApiResponse(responseCode = "403", description = "Forbidden – user not authorized to create folder for another user")
  })
  @PostMapping
  public ResponseEntity<Folder> createFolder(
    @RequestBody FolderDTO folderDTO,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

    logger.info("Authenticated userId: {}", userDetails.getUserId());
    logger.info("DTO userId: {}", folderDTO.getUserId());

    if (userDetails.getUserId() != folderDTO.getUserId()) {
      throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Cannot create folder for another user");
    }

    Folder createdFolder = folderFavoriteService.createFolder(folderDTO);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdFolder);

  }

  /**
   * Get all folders for a user.
   *
   * @param userId the ID of the user
   * @param userDetails the authenticated user details
   * @return a list of folders for the user
   */
  @Operation(
    summary = "Get folders for a user",
    description = "Returns all folders for the authenticated user."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Folders retrieved"),
    @ApiResponse(responseCode = "403", description = "Access denied"),
    @ApiResponse(responseCode = "404", description = "No folders found")
  })
  @GetMapping("/user/{userId}")

  public ResponseEntity<List<Folder>> getFoldersForUser(
    @PathVariable int userId,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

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
  @Operation(
    summary = "Update folder name",
    description = "Updates the name of a folder owned by the authenticated user."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Folder name updated"),
    @ApiResponse(responseCode = "403", description = "Not your folder"),
    @ApiResponse(responseCode = "404", description = "Folder not found")
  })
  @PutMapping
  public ResponseEntity<Folder> updateFolderName(
    @RequestBody UpdateFolderNameDTO dto,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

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
  @Operation(
    summary = "Delete a folder",
    description = "Deletes a folder owned by the authenticated user."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Folder deleted"),
    @ApiResponse(responseCode = "403", description = "Not your folder"),
    @ApiResponse(responseCode = "404", description = "Folder not found")
  })
  @DeleteMapping("/{folderId}")
  public ResponseEntity<Void> deleteFolder(
    @PathVariable int folderId,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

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
  @Operation(
    summary = "Add a hotel to favorites in a folder",
    description = "Adds a favorite hotel to the specified folder, owned by the authenticated user."
  )
  @ApiResponses(value = {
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
  @Operation(
    summary = "Get favorite hotels in a folder",
    description = "Returns the list of favorite hotels in the specified folder."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Favorites retrieved"),
    @ApiResponse(responseCode = "403", description = "Not your folder"),
    @ApiResponse(responseCode = "404", description = "Folder not found")
  })
  @GetMapping("/{folderId}/favorites")
  public ResponseEntity<List<FavoriteDTO>> getFavoritesInFolder(
    @PathVariable int folderId,
    @AuthenticationPrincipal AccessUserDetails userDetails) {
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
  @Operation(
    summary = "Move a favorite to a new folder",
    description = "Moves a favorite hotel to a different folder, ensuring ownership."
  )
  @ApiResponses(value = {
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
    Favorite updatedFavorite = folderFavoriteService.moveFavoriteToNewFolder(favoriteId, dto.getFolderId());
    return ResponseEntity.ok(updatedFavorite);
  }

  /**
   * Delete a favorite hotel.
   *
   * @param favoriteId the ID of the favorite hotel
   * @param userDetails the authenticated user details
   * @return a response entity with no content
   */
  @Operation(
    summary = "Delete a favorite",
    description = "Deletes a favorite hotel from the authenticated user's folder."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Favorite deleted"),
    @ApiResponse(responseCode = "403", description = "Not your favorite"),
    @ApiResponse(responseCode = "404", description = "Favorite not found")
  })
  @DeleteMapping("/favorites/{favoriteId}")
  public ResponseEntity<Void> deleteFavorite(
    @PathVariable int favoriteId,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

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
