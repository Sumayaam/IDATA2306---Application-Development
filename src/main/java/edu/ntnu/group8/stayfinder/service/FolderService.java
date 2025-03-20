package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Folder;
import edu.ntnu.group8.stayfinder.repository.FolderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class for managing Folder entities.
 */
@Service
public class FolderService {
  private final FolderRepository folderRepository;

  /**
   * Constructor for FolderService.
   *
   * @param folderRepository The repository for folders
   */
  @Autowired
  public FolderService(FolderRepository folderRepository) {
    this.folderRepository = folderRepository;
  }

  /**
   * Create a new folder.
   *
   * @param name the name of the folder
   * @param createdAt the creation time of the folder
   * @return the created folder
   */
  public Folder createFolder(String name, LocalTime createdAt) {
    Folder folder = new Folder(name, createdAt);
    return folderRepository.save(folder);
  }

  /**
   * Find folders by their name.
   *
   * @param name the name of the folder
   * @return a list of folders matching the given name
   */
  public List<Folder> getFoldersByName(String name) {
    return folderRepository.findByName(name);
  }

  /**
   * Find folders created at a specific time.
   *
   * @param createdAt the creation time to search for
   * @return a list of folders created at the specified time
   */
  public List<Folder> getFoldersByCreatedAt(LocalTime createdAt) {
    return folderRepository.findByCreatedAt(createdAt);
  }

}
