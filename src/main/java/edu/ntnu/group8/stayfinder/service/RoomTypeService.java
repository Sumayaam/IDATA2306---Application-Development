package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.repository.RoomTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing room types.
 */
@Service
public class RoomTypeService {

    private final RoomTypeRepository roomTypeRepository;

    /**
     * Constructor for RoomTypeService.
     *
     * @param roomTypeRepository Repository for RoomType entity
     */
    public RoomTypeService(RoomTypeRepository roomTypeRepository) {
        this.roomTypeRepository = roomTypeRepository;
    }

}
