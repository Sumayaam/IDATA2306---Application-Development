package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Currencies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for accessing Currencies from the database.
 * Provides standard CRUD operations through JpaRepository.
 */
@Repository
public interface CurrenciesRepository extends JpaRepository<Currencies, Integer> {
}
