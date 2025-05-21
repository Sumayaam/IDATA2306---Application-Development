package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class UserDTO {
  private int id;
  private String firstName;
  private String lastName;
  private String email;
  private String role;

  /**
   * Default constructor.
   */
  public UserDTO() {
  }

  /**
   * Constructor with parameters.
   *
   * @param id        id of the user
   * @param firstName first name of the user
   * @param lastName  last name of the user
   * @param email     email of the user
   * @param role      role of the user
   */
  public UserDTO(int id, String firstName, String lastName, String email, String role) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.role = role;
  }

  /**
   * Get the user ID.
   *
   * @return the user ID
   */
  public int getId() {
    return id;
  }

  /**
   * Set the user ID.
   *
   * @param id the user ID
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Get the first name of the user.
   *
   * @return the first name of the user
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Set the first name of the user.
   *
   * @param firstName the first name of the user
   */
  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  /**
   * Get the last name of the user.
   *
   * @return the last name of the user
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * Set the last name of the user.
   *
   * @param lastName the last name of the user
   */
  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  /**
   * Get the email of the user.
   *
   * @return the email of the user
   */
  public String getEmail() {
    return email;
  }

  /**
   * Set the email of the user.
   *
   * @param email the email of the user
   */
  public void setEmail(String email) {
    this.email = email;
  }

  /**
   * Get the role of the user.
   *
   * @return the role of the user
   */
  public String getRole() {
    return role;
  }

  /**
   * Set the role of the user.
   *
   * @param role the role of the user
   */
  public void setRole(String role) {
    this.role = role;
  }
}
