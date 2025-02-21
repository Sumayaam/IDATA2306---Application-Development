package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomTypeRepository extends JpaRepository<RoomType, Integer> {

    /**
     * Find a room type by its name.
     *
     * @param name Name of the room type
     * @return Optional containing the room type if found
     */
    Optional<RoomType> findByName(String name);

    /**
     * Check if a room type with the given name exists.
     *
     * @param name Name of the room type
     * @return True if a room type with the given name exists, false otherwise
     */
    boolean existsByName(String name);
}

// TODO: Bruk RoomTypeRepository i en service
// - Opprett RoomTypeService som bruker RoomTypeRepository
// - Legg til metoder for å hente, sjekke og lagre RoomType