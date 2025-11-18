package com.softwarebhayya.ratings_service.repo;

import com.softwarebhayya.ratings_service.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatingRepo extends JpaRepository<Rating, Long> {

    Rating findByName(String name);
    List<Rating> findAllByAvgRatingBetween(double min, double max);
}
