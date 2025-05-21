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
  // Uses the default methods from JpaRepository
}

