package com.foodapp.menu_service.api;

import com.foodapp.menu_service.model.MenuItem;
import com.foodapp.menu_service.repo.MenuRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
public class MenuController {

    private final MenuRepo repo;

    public MenuController(MenuRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public MenuItem create(@RequestBody MenuItem item) {
        return repo.save(item);
    }

    @GetMapping
    public List<MenuItem> byRestaurant(@RequestParam String restaurantId) {
        return repo.findByRestaurantId(restaurantId);
    }

    @GetMapping("/all")
    public List<MenuItem> all() {
        return repo.findAll();
    }
}
