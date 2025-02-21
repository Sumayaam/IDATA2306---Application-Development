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
   * Find websites by website name.
   * @param websiteName The name of the website to search for.
   * @return List of websites matching the name.
   */
  List<Website> findByWebsiteName(String websiteName);

  /**
   * Find websites by website URL.
   * @param websiteUrl The URL of the website to search for.
   * @return List of websites matching the URL.
   */
  List<Website> findByWebsiteUrl(String websiteUrl);

    /**
     * Find websites by website description.
     * @param websiteDescription The description of the website to search for.
     * @return List of websites matching the description.
     */
    List<Website> findByWebsiteDescription(String websiteDescription);

    // TODO: Add more query methods here
}
