package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class PasswordChangeRequest {
  private String currentPassword;
  private String newPassword;

  // Getters and Setters
  public String getCurrentPassword() {
    return currentPassword;
  }

  public void setCurrentPassword(String currentPassword) {
    this.currentPassword = currentPassword;
  }

  public String getNewPassword() {
    return newPassword;
  }

  public void setNewPassword(String newPassword) {
    this.newPassword = newPassword;
  }
}

