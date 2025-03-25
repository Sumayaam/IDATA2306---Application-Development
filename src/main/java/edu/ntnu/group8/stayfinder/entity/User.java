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
   * @param username Username of the user.
   * @param password Password of the user.
   * @param role Role of the user.
   */
  public User(String firstName, String lastName, String email,
              String phoneNumber, String username, String password,
              String role) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.username = username;
    this.password = password;
    this.role = role;
  }



}
