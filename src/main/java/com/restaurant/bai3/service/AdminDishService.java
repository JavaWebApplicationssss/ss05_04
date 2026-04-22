package com.restaurant.bai3.service;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {
    // Giả lập DB
    private List<Dish> mockDb = new ArrayList<>();

    public AdminDishService() {
        mockDb.add(new Dish(1L, "Cá hồi nướng Tây Bắc", 250000.0, true));
        mockDb.add(new Dish(2L, "Bò Wagyu sốt vang", 1200000.0, false));
    }

    public Dish findById(Long id) {
        return mockDb.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void updateDish(Dish updatedDish) {
        for (int i = 0; i < mockDb.size(); i++) {
            if (mockDb.get(i).getId().equals(updatedDish.getId())) {
                mockDb.set(i, updatedDish);
                break;
            }
        }
    }

    public List<Dish> getAll() {
        return mockDb;
    }

}