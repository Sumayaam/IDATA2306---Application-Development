package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class UpdateFolderNameDTO {
  private int folderId;
  private String newName;

  /**
   * Default constructor.
   *
   * @param folderId the ID of the folder
   * @param newName the new name of the folder
   */
  public UpdateFolderNameDTO(int folderId, String newName) {
    this.folderId = folderId;
    this.newName = newName;
  }

  /**
   * Get the ID of the folder.
   *
   * @return the ID of the folder
   */
  public int getFolderId() {
    return folderId;
  }

  /**
   * Set the ID of the folder.
   *
   * @param folderId the ID of the folder
   */
  public void setFolderId(int folderId) {
    this.folderId = folderId;
  }

  /**
   * Get the new name of the folder.
   *
   * @return the new name of the folder
   */
  public String getNewName() {
    return newName;
  }

  /**
   * Set the new name of the folder.
   *
   * @param newName the new name of the folder
   */
  public void setNewName(String newName) {
    this.newName = newName;
  }
}
