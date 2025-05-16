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
  public UserDTO() {}

  /**
   * Constructor with parameters.
   *
   * @param id id of the user
   * @param firstName first name of the user
   * @param lastName last name of the user
   * @param email email of the user
   * @param role role of the user
   */
  public UserDTO(int id, String firstName, String lastName, String email, String role) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.role = role;
  }

  // Getters and setters
  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getRole() {
    return role;
  }

  public void setRole(String role) {
    this.role = role;
  }
}
