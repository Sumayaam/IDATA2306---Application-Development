package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;

/**
 * Class to represent a website associated with a hotel.
 */
@Entity
@Table(name = "websites")
public class Website {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "website_id")
  private int websiteId;

  @Column(name = "website_name", nullable = false, length = 100)
  private String websiteName;

  @Column(name = "website_url", nullable = false, length = 255)
  private String websiteUrl;

  @Column(name = "website_description", columnDefinition = "TEXT")
  private String websiteDescription;

  /**
   * Default constructor.
   */
  public Website() {
  }

  /**
   * Constructs a new Website object.
   *
   * @param websiteName        Name of the website.
   * @param websiteUrl         URL of the website.
   * @param websiteDescription Description of the website.
   */
  public Website(String websiteName, String websiteUrl, String websiteDescription) {
    this.websiteName = websiteName;
    this.websiteUrl = websiteUrl;
    this.websiteDescription = websiteDescription;
  }

  /**
   * Gets the website ID.
   *
   * @return Website ID.
   */
  public int getWebsiteId() {
    return websiteId;
  }

  /**
   * Sets the website ID.
   *
   * @param websiteId Website ID.
   */
  public void setWebsiteId(int websiteId) {
    this.websiteId = websiteId;
  }

  /**
   * Gets the website name.
   *
   * @return Website name.
   */
  public String getWebsiteName() {
    return websiteName;
  }

  /**
   * Sets the website name.
   *
   * @param websiteName Website name.
   */
  public void setWebsiteName(String websiteName) {
    this.websiteName = websiteName;
  }

  /**
   * Gets the website URL.
   *
   * @return Website URL.
   */
  public String getWebsiteUrl() {
    return websiteUrl;
  }

  /**
   * Sets the website URL.
   *
   * @param websiteUrl Website URL.
   */
  public void setWebsiteUrl(String websiteUrl) {
    this.websiteUrl = websiteUrl;
  }

  /**
   * Gets the website description.
   *
   * @return Website description.
   */
  public String getWebsiteDescription() {
    return websiteDescription;
  }

  /**
   * Sets the website description.
   *
   * @param websiteDescription Website description.
   */
  public void setWebsiteDescription(String websiteDescription) {
    this.websiteDescription = websiteDescription;
  }

}
