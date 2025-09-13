package com.foodapp.menu_service.repo;

import com.foodapp.menu_service.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MenuRepo extends JpaRepository<MenuItem, Long> {

    List<MenuItem> findByRestaurantId(String restaurantId);
}
