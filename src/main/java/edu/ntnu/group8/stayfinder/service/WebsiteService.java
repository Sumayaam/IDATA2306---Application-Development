package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Website;
import edu.ntnu.group8.stayfinder.repository.WebsiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing websites.
 */
@Service
public class WebsiteService {
  private final WebsiteRepository websiteRepository;

  /**
   * Constructor for WebsiteService.
   *
   * @param websiteRepository The repository for websites.
   */
  @Autowired
  public WebsiteService(WebsiteRepository websiteRepository) {
    this.websiteRepository = websiteRepository;
  }

  /**
   * Get all websites.
   *
   * @return List of all websites.
   */
  public List<Website> getAllWebsites() {
    return websiteRepository.findAll();
  }

}
