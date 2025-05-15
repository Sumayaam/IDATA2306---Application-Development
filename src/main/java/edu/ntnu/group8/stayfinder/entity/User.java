package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Represents a user in the system.
 */
@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "user_id")
  private int id;

  @Column(name = "first_name")
  private String firstName;

  @Column(name = "last_name")
  private String lastName;

  @Column(name = "email")
  private String email;

  @Column(name = "password")
  private String password;

  @Column(name = "role")
  private String role;

  /**
   * Default constructor.
   */
  public User() {
  }

  /**
   * Constructs a new User object.
   *
   * @param firstName First name of the user.
   * @param lastName  Last name of the user.
   * @param email     Email of the user.
   * @param password  Password of the user.
   * @param role      Role of the user.
   */
  public User(String firstName, String lastName, String email,
              String password,
              String role) {

    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.password = password;
    this.role = role;
  }

  /**
   * Constructor with only email and password.
   *
   * @param email    the email of the user
   * @param password the password of the user
   */
  public User(String email, String password) {
    this.email = email;
    this.password = password;
  }

  /**
   * Gets the ID of the user.
   *
   * @return the ID of the user
   */
  public int getId() {
    return id;
  }

  /**
   * Sets the ID of the user.
   *
   * @param id the ID of the user
   */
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

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getRole() {
    return role;
  }


  public void setRole(String role) {
    this.role = role;
  }

  /**
   * Adds a role to the user.

   */
  public void addRole(String role) {
    this.role = role;
  }


  public boolean isAdmin() {
    return this.hasRole("ADMIN");
  }

  public boolean isUser() {
    return this.hasRole("USER");
  }

  /**
   * Checks if the user has a specific role.
   * @param roleName the name of the role to check
   * @return true if the user has the role, false otherwise
   */
  public boolean hasRole(String roleName) {
    return this.role != null && this.role.equals(roleName);
  }
}

