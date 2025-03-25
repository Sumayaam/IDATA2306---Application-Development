package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "user_id")
  private int id;

  @Column(name="first_name")
  private String firstName;

  @Column(name="last_name")
  private String lastName;

  @Column(name="email")
  private String email;

  @Column(name="phone")
  private String phoneNumber;

  @Column(name="username")
  private String username;

  @Column(name="password")
  private String password;

  @Column(name="role")
  private String role;

  /**
   * Default constructor.
   */
  public User() {}

  /**
   * Constructs a new User object.
   *
   * @param firstName First name of the user.
   * @param lastName Last name of the user.
   * @param email Email of the user.
   * @param phoneNumber Phone number of the user.
   * @param password Password of the user.
   * @param role Role of the user.
   */
  public User(String firstName, String lastName, String email,
              String phoneNumber, String password,
              String role) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.password = password;
    this.role = role;
  }

  /**
   * Constructor with email and password for the User class.
   *
   * @param email    the email of the user
   * @param password the password of the user
   */
  public User(String email, String password) {
    this.email = email;
    this.password = password;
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

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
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


  public void addRole(String role) {
    this.role = role;
  }


  public boolean isAdmin() {
    return this.hasRole("ROLE_ADMIN");
  }

  public boolean isUser() {
    return this.hasRole("ROLE_USER");
  }


  public boolean hasRole(String roleName) {
    return this.role != null && this.role.equals(roleName);
  }
}

