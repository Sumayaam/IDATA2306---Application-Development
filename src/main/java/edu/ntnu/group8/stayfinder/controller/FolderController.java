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

  @Autowired
  public FolderController(FolderService folderService) {
    this.folderService = folderService;
  }

  @PostMapping
  public Folder createFolder(@RequestParam String name, @RequestParam String createdAt) {
    LocalTime createdTime = LocalTime.parse(createdAt);
    return folderService.createFolder(name, createdTime);
  }

  @GetMapping("/{id}")
  public Optional<Folder> getFolderById(@PathVariable int id) {
    return folderService.getFolderById(id);
  }

  @GetMapping("/search")
  public List<Folder> getFoldersByName(@RequestParam String name) {
    return folderService.getFoldersByName(name);
  }

  @PutMapping("/{id}")
  public Optional<Folder> updateFolder(
      @PathVariable int id,
      @RequestParam String name,
      @RequestParam String createdAt) {
    LocalTime createdTime = LocalTime.parse(createdAt);
    return folderService.updateFolder(id, name, createdTime);
  }

  @DeleteMapping("/{id}")
  public void deleteFolder(@PathVariable int id) {
    folderService.deleteFolder(id);
  }
}
