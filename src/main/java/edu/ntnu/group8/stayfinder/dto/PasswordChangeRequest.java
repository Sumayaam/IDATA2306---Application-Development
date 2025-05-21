package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class PasswordChangeRequest {
  private String currentPassword;
  private String newPassword;

  /**
   * Default constructor.
   *
   * @param currentPassword the current password of the user
   * @param newPassword the new password of the user
   */
  public PasswordChangeRequest(String currentPassword, String newPassword) {
    this.currentPassword = currentPassword;
    this.newPassword = newPassword;
  }

  /**
   * Get the current password of the user.
   *
   * @return the current password of the user
   */
  public String getCurrentPassword() {
    return currentPassword;
  }

  /**
   * Set the current password of the user.
   *
   * @param currentPassword the current password of the user
   */
  public void setCurrentPassword(String currentPassword) {
    this.currentPassword = currentPassword;
  }

  /**
   * Get the new password of the user.
   *
   * @return the new password of the user
   */
  public String getNewPassword() {
    return newPassword;
  }

  /**
   * Set the new password of the user.
   *
   * @param newPassword the new password of the user
   */
  public void setNewPassword(String newPassword) {
    this.newPassword = newPassword;
  }
}

