package com.foodapp.restaurant_service.api;

import com.foodapp.restaurant_service.model.Restaurant;
import com.foodapp.restaurant_service.repo.RestaurantRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

  private final RestaurantRepo repo;
  private final WebClient menuClient;

  public RestaurantController(RestaurantRepo repo, @Value("${menu.base-url}") String menuBaseUrl) {
    this.repo = repo;
    this.menuClient = WebClient.builder().baseUrl(menuBaseUrl).build();
  }

  @PostMapping
  public Restaurant create(@RequestBody Restaurant r) {
    return repo.save(r);
  }

  @GetMapping
  public List<Restaurant> getAll() {
    return repo.findAll();
  }

  @GetMapping("/{id}")
  public Optional<Restaurant> getOne(@PathVariable String id) {
    return repo.findById(id);
  }

  @GetMapping("/{id}/menu")
  public Object getMenu(@PathVariable String id) {
    return menuClient.get()
        .uri("/menu-items?restaurantId=" + id)
        .retrieve()
        .bodyToMono(Object.class)
        .block(); 
  }
}
