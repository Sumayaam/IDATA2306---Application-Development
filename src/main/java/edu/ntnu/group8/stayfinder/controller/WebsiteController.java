package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Website;
import edu.ntnu.group8.stayfinder.service.WebsiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/websites")
public class WebsiteController {

  private WebsiteService websiteService;

  /**
   * Constructor for the WebsiteController.
   *
   * @param websiteService the service class for managing Website entities
   */
  @Autowired
  public WebsiteController(WebsiteService websiteService) {
    this.websiteService = websiteService;
  }

  // TODO: Implement the methods for the WebsiteController here!

  /**
   * Get all websites.
   * @return List of all websites.
   */
  @GetMapping
  public ResponseEntity<List<Website>> getAllWebsites() {
    List<Website> websites = websiteService.getAllWebsites();
    return new ResponseEntity<>(websites, HttpStatus.OK);
  }

}
