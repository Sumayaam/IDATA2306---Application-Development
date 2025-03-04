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
   * Find a folder by its ID.
   *
   * @param id the ID of the folder
   * @return an Optional containing the found folder or empty if not found
   */
  public Optional<Folder> getFolderById(int id) {
    return folderRepository.findById(id);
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

  /**
   * Update an existing folder.
   *
   * @param id the ID of the folder to update
   * @param name the new name of the folder
   * @param createdAt the new creation time
   * @return the updated folder, or an empty Optional if not found
   */
  public Optional<Folder> updateFolder(int id, String name, LocalTime createdAt) {
    Optional<Folder> folderOptional = folderRepository.findById(id);
    if (folderOptional.isPresent()) {
      Folder folder = folderOptional.get();
      folder.setName(name);
      folder.setCreatedAt(createdAt);
      return Optional.of(folderRepository.save(folder));
    }
    return Optional.empty();
  }

  /**
   * Delete a folder by its ID.
   *
   * @param id the ID of the folder to delete
   */
  public void deleteFolder(int id) {
    folderRepository.deleteById(id);
  }
}
