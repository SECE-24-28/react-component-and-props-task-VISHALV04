package com.example.campusshuttletracker.repository;

import com.example.campusshuttletracker.model.Shuttle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShuttleRepository extends JpaRepository<Shuttle, Long> {
    // You can add custom queries here later, e.g. findByRouteName(String routeName)
}
