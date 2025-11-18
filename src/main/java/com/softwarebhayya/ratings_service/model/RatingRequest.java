package com.softwarebhayya.ratings_service.model;

import lombok.Data;

@Data
public class RatingRequest {
    private String name;
    private double stars;
}
