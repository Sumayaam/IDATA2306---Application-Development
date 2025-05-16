package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Website;
import edu.ntnu.group8.stayfinder.service.WebsiteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


/**
 * Controller to handle website-related API requests.
 *
 * <p>This controller exposes endpoints for managing websites, including retrieving all websites.
 * </p>
 */
@RestController
@RequestMapping("/api/websites")
public class WebsiteController {

  private static final Logger logger = LoggerFactory.getLogger(WebsiteController.class);

  private final WebsiteService websiteService;

  /**
   * Constructor for the WebsiteController.
   *
   * @param websiteService the service class for managing Website entities
   */
  @Autowired
  public WebsiteController(WebsiteService websiteService) {
    this.websiteService = websiteService;
  }

  /**
   * Fetches all websites from the database.
   *
   * @return a ResponseEntity containing a list of all websites and an HTTP status of OK
   */
  @Operation(summary = "Get all websites",
      description = "Returns a list of all websites available in the system.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully retrieved websites"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping
  public ResponseEntity<List<Website>> getAllWebsites() {
    try {
      logger.info("Fetching all websites...");
      List<Website> websites = websiteService.getAllWebsites();
      logger.info("Successfully retrieved {} websites.", websites.size());
      return new ResponseEntity<>(websites, HttpStatus.OK);
    } catch (Exception e) {
      logger.error("Error fetching websites: {}", e.getMessage());
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }
}
