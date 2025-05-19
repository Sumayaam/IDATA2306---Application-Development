package edu.ntnu.group8.stayfinder.security;

import edu.ntnu.group8.stayfinder.entity.User;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Contains authentication information, needed by UserDetailsService.
 */
public class AccessUserDetails implements UserDetails {
  private final String email;
  private final String password;
  private final Integer userId;
  private final List<GrantedAuthority> authorities = new LinkedList<>();

  /**
   * Create access object.
   *
   * @param user Teh user to copy data from
   */
  public AccessUserDetails(User user) {
    this.email = user.getEmail();
    this.password = user.getPassword();
    this.userId = user.getId();
    this.convertRoles(user.getRole());
  }

  /**
   * Convert roles to authorities.
   *
   * @param role The roles to convert
   */
  private void convertRoles(String role) {
    authorities.clear();
    authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
  }

  /**
   * Get the authorities granted to the user.
   *
   * @return authorities
   */
  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return authorities;
  }

  /**
   * Check if the user has a specific role.
   *
   * @param role The role to check
   * @return true if the user has the role
   */
  public boolean hasRole(String role) {
    return authorities.contains(new SimpleGrantedAuthority("ROLE_" + role));
  }

  /**
   * Get the password used to authenticate the user.
   *
   * @return password
   */
  @Override
  public String getPassword() {
    return password;
  }

  /**
   * Get the username used to authenticate the user.
   *
   * @return email
   */
  @Override
  public String getUsername() {
    return this.email;
  }

  /**
   * Get the user ID.
   *
   * @return userId
   */
  public Integer getUserId() {
    return userId;
  }

  /**
   * Indicates whether the user's account is enabled or not? don't understand this.
   *
   * @return true if the user's account is enabled
   */

  @Override
  public boolean isEnabled() {
    return true;
  }
}
