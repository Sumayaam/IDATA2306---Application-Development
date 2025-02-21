package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.repository.RoomTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomTypeService {

    private final RoomTypeRepository roomTypeRepository;

    /**
     * Constructor-based dependency injection
     *
     * @param roomTypeRepository Repository for RoomType entity
     */
    public RoomTypeService(RoomTypeRepository roomTypeRepository) {
        this.roomTypeRepository = roomTypeRepository;
    }

    /**
     * Get all room types.
     *
     * @return List of all room types
     */
    public List<RoomType> getAllRoomTypes() {
        return roomTypeRepository.findAll();
    }

    /**
     * Get a room type by its ID.
     *
     * @param id Room type ID
     * @return Optional containing the room type if found
     */
    public Optional<RoomType> getRoomTypeById(int id) {
        return roomTypeRepository.findById(id);
    }

    /**
     * Find a room type by its name.
     *
     * @param name Room type name
     * @return Optional containing the room type if found
     */
    public Optional<RoomType> getRoomTypeByName(String name) {
        return roomTypeRepository.findByName(name);
    }

    /**
     * Check if a room type exists by name.
     *
     * @param name Room type name
     * @return true if the room type exists, false otherwise
     */
    public boolean roomTypeExists(String name) {
        return roomTypeRepository.existsByName(name);
    }

    /**
     * Save or update a room type.
     *
     * @param roomType RoomType object to save
     * @return Saved room type object
     */
    public RoomType saveRoomType(RoomType roomType) {
        return roomTypeRepository.save(roomType);
    }

    /**
     * Delete a room type by its ID.
     *
     * @param id Room type ID to delete
     */
    public void deleteRoomType(int id) {
        roomTypeRepository.deleteById(id);
    }
}
