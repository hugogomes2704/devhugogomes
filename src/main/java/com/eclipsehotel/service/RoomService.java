package com.eclipsehotel.service;

import com.eclipsehotel.entity.Room;
import com.eclipsehotel.repository.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    private final RoomRepository repository;
    private final Logger logger = LoggerFactory.getLogger(RoomService.class);

    public RoomService(RoomRepository repository) {
        this.repository = repository;
    }

    @Cacheable("rooms")
    public List<Room> findAll() {
        logger.debug("Fetching all rooms");
        return repository.findAll();
    }

    @Cacheable(value = "rooms", key = "#id")
    public Optional<Room> findById(Long id) {
        logger.debug("Fetching room {}", id);
        return repository.findById(id);
    }

    @CacheEvict(value = "rooms", allEntries = true)
    public Room save(Room room) {
        logger.debug("Saving room {}", room.getNumber());
        return repository.save(room);
    }

    @CacheEvict(value = "rooms", allEntries = true)
    public void delete(Long id) {
        logger.debug("Deleting room {}", id);
        repository.deleteById(id);
    }
}
