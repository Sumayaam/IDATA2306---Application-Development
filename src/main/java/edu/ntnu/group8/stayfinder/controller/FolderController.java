package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.service.FolderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/folders")
public class FolderController {

  private final FolderService folderService;

  /**
   * Constructor for the FolderController
   *
   * @param folderService the service class for managing Folder entities
   */
  @Autowired
  public FolderController(FolderService folderService) {
    this.folderService = folderService;
  }

  // TODO: Implement the methods for the FolderController here!

}
