package com.example.demo.FoodController;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/foods")
public class FoodController {

    List<Food> foods = new ArrayList<>();

  
    @GetMapping
    public List<Food> getAllFoods() {
        return foods;
    }

   
    @GetMapping("/{id}")
    public Food getFoodById(@PathVariable int id) {
        return foods.stream()
                .filter(f -> f.getFoodId() == id)
                .findFirst()
                .orElse(null);
    }

   
    @GetMapping("/category")
    public List<Food> getByCategory(@RequestParam String category) {
        return foods.stream()
                .filter(f -> f.getCategory().equalsIgnoreCase(category))
                .toList();
    }

  
    @PostMapping
    public String addFood(@RequestBody Food food) {
        foods.add(food);
        return "Food added successfully";
    }

  
    @PutMapping("/{id}")
    public String updateFood(@PathVariable int id,
                             @RequestBody Food newFood) {

        for (Food food : foods) {
            if (food.getFoodId() == id) {
                food.setFoodName(newFood.getFoodName());
                food.setCategory(newFood.getCategory());
                food.setPrice(newFood.getPrice());

                return "Food updated successfully";
            }
        }

        return "Food not found";
    }

 
    public String deleteFood(@PathVariable int id) {

        boolean removed = foods.removeIf(
                f -> f.getFoodId() == id
        );

        if (removed) {
            return "Food deleted successfully";
        }

        return "Food not found";
    }
}