package com.example.campusshuttletracker.controller;

import com.example.campusshuttletracker.model.Shuttle;
import com.example.campusshuttletracker.service.ShuttleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shuttles")
@CrossOrigin(origins = "*")
public class ShuttleController {

    private final ShuttleService service;

    public ShuttleController(ShuttleService service) {
        this.service = service;
    }

    // GET /shuttles
    @GetMapping
    public List<Shuttle> getAll() {
        return service.getAll();
    }

    // GET /shuttles/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Shuttle> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /shuttles
    @PostMapping
    public ResponseEntity<Shuttle> add(@RequestBody Shuttle shuttle) {
        Shuttle saved = service.addShuttle(shuttle);
        return ResponseEntity.ok(saved);
    }

    // PUT /shuttles/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Shuttle> update(@PathVariable Long id, @RequestBody Shuttle shuttle) {
        return service.updateShuttle(id, shuttle)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /shuttles/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteShuttle(id);
        return ResponseEntity.noContent().build();
    }
}
