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

  @Autowired
  private WebsiteService websiteService;

  /**
   * Get all websites.
   * @return List of all websites.
   */
  @GetMapping
  public ResponseEntity<List<Website>> getAllWebsites() {
    List<Website> websites = websiteService.getAllWebsites();
    return new ResponseEntity<>(websites, HttpStatus.OK);
  }

  /**
   * Get a website by its ID.
   * @param websiteId Website ID.
   * @return Website if found, otherwise 404.
   */
  @GetMapping("/{websiteId}")
  public ResponseEntity<Website> getWebsiteById(@PathVariable int websiteId) {
    Optional<Website> website = websiteService.getWebsiteById(websiteId);
    return website.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
  }

  /**
   * Search websites by name.
   * @param name Website name.
   * @return List of matching websites.
   */
  @GetMapping("/search")
  public ResponseEntity<List<Website>> getWebsitesByName(@RequestParam String name) {
    List<Website> websites = websiteService.getWebsitesByName(name);
    return new ResponseEntity<>(websites, HttpStatus.OK);
  }

  /**
   * Create a new website.
   * @param website Website object.
   * @return Created website.
   */
  @PostMapping
  public ResponseEntity<Website> createWebsite(@RequestBody Website website) {
    Website savedWebsite = websiteService.saveWebsite(website);
    return new ResponseEntity<>(savedWebsite, HttpStatus.CREATED);
  }

  /**
   * Update an existing website.
   * @param websiteId Website ID.
   * @param website Updated website object.
   * @return Updated website or 404 if not found.
   */
  @PutMapping("/{websiteId}")
  public ResponseEntity<Website> updateWebsite(@PathVariable int websiteId, @RequestBody Website website) {
    if (websiteService.getWebsiteById(websiteId).isPresent()) {
      website.setWebsiteId(websiteId); // Ensure the ID matches
      Website updatedWebsite = websiteService.saveWebsite(website);
      return new ResponseEntity<>(updatedWebsite, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  /**
   * Delete a website by its ID.
   * @param websiteId Website ID.
   * @return No content if deleted, 404 if not found.
   */
  @DeleteMapping("/{websiteId}")
  public ResponseEntity<Void> deleteWebsite(@PathVariable int websiteId) {
    if (websiteService.getWebsiteById(websiteId).isPresent()) {
      websiteService.deleteWebsite(websiteId);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }
}
