package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Website;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for the Website entity.
 */
@Repository
public interface WebsiteRepository extends JpaRepository<Website, Integer> {

  /**
   * Find a website by its name.
   *
   * @param name the name of the website
   * @return a list of websites matching the given name
   */
  List<Website> findByName(String name);

  /**
   * Check if a website exists by its name.
   *
   * @param name the name of the website
   * @return true if the website exists, false otherwise
   */
  boolean existsByName(String name);
}

