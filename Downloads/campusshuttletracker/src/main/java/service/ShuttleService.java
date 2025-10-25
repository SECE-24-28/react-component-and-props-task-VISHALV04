package com.example.campusshuttletracker.service;

import com.example.campusshuttletracker.model.Shuttle;
import com.example.campusshuttletracker.repository.ShuttleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShuttleService {

    private final ShuttleRepository repo;

    // Constructor injection
    public ShuttleService(ShuttleRepository repo) {
        this.repo = repo;
    }

    // Get all shuttles
    public List<Shuttle> getAll() {
        return repo.findAll();
    }

    // Get one by id
    public Optional<Shuttle> getById(Long id) {
        return repo.findById(id);
    }

    // Add new shuttle
    public Shuttle addShuttle(Shuttle shuttle) {
        return repo.save(shuttle);
    }

    // Update shuttle (simple replace)
    public Optional<Shuttle> updateShuttle(Long id, Shuttle updated) {
        return repo.findById(id).map(existing -> {
            existing.setRouteName(updated.getRouteName());
            existing.setDriverName(updated.getDriverName());
            existing.setCurrentLocation(updated.getCurrentLocation());
            existing.setStatus(updated.getStatus());
            return repo.save(existing);
        });
    }

    // Delete shuttle
    public void deleteShuttle(Long id) {
        repo.deleteById(id);
    }
}
