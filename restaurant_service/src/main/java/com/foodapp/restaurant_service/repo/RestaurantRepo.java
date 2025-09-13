package com.foodapp.restaurant_service.repo;

import com.foodapp.restaurant_service.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepo extends JpaRepository<Restaurant, String> {}
