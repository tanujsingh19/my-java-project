package com.zestyzone.controller;

import com.zestyzone.entity.MenuItem;
import com.zestyzone.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
@CrossOrigin("*")
public class MenuController {

    @Autowired
    private MenuRepository repo;

    @GetMapping
    public List<MenuItem> getMenu(@RequestParam(required = false) String restaurant) {

        // If no restaurant selected → return all menu
        if (restaurant == null || restaurant.isEmpty()) {
            return repo.findAll();
        }

        // If restaurant selected → filter
        return repo.findByRestaurant(restaurant);
    }
}