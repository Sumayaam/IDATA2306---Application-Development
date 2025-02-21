package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Website;
import edu.ntnu.group8.stayfinder.repository.WebsiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WebsiteService {

  @Autowired
  private WebsiteRepository websiteRepository;

  /**
   * Get all websites.
   *
   * @return List of all websites.
   */
  public List<Website> getAllWebsites() {
    return websiteRepository.findAll();
  }

  /**
   * Get a website by its ID.
   *
   * @param websiteId Website ID to search for.
   * @return Optional containing the website if found, otherwise empty.
   */
  public Optional<Website> getWebsiteById(int websiteId) {
    return websiteRepository.findById(websiteId);
  }

  /**
   * Find websites by name.
   *
   * @param websiteName Website name to search for.
   * @return List of websites matching the name.
   */
  public List<Website> getWebsitesByName(String websiteName) {
    return websiteRepository.findByWebsiteName(websiteName);
  }

  /**
   * Find websites by URL.
   *
   * @param websiteUrl Website URL to search for.
   * @return List of websites matching the URL.
   */
  public List<Website> getWebsitesByUrl(String websiteUrl) {
    return websiteRepository.findByWebsiteUrl(websiteUrl);
  }

  /**
   * Find websites by description.
   *
   * @param websiteDescription Website description to search for.
   * @return List of websites matching the description.
   */
  public List<Website> getWebsitesByDescription(String websiteDescription) {
    return websiteRepository.findByWebsiteDescription(websiteDescription);
  }

  /**
   * Save or update a website.
   *
   * @param website Website object to save or update.
   * @return Saved or updated website object.
   */
  public Website saveWebsite(Website website) {
    return websiteRepository.save(website);
  }

  /**
   * Delete a website by its ID.
   *
   * @param websiteId Website ID to delete.
   */
  public void deleteWebsite(int websiteId) {
    websiteRepository.deleteById(websiteId);
  }
}
