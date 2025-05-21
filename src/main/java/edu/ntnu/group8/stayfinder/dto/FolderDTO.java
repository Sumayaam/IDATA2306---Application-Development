package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */

public class FolderDTO {
  private int userId;
  private String folderName;

  /**
   * Constructs a new FolderDTO.
   *
   * @param userId the ID of the user
   * @param folderName the name of the folder
   */
  public FolderDTO(int userId, String folderName) {
    this.userId = userId;
    this.folderName = folderName;
  }

  /**
   * Get the user ID.
   *
   * @return the user ID
   */
  public int getUserId() {
    return userId;
  }

  /**
   * Set the user ID.
   *
   * @param userId the user ID
   */
  public void setUserId(int userId) {
    this.userId = userId;
  }

  /**
   * Get the folder name.
   *
   * @return the folder name
   */
  public String getFolderName() {
    return folderName;
  }

  /**
   * Set the folder name.
   *
   * @param folderName the folder name
   */
  public void setFolderName(String folderName) {
    this.folderName = folderName;
  }
}
