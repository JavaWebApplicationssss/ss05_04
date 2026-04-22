package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.AdminDishService;
import com.restaurant.common.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {

    @Autowired
    private AdminDishService dishService;

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Dish dish = dishService.findById(id);

        // Bẫy dữ liệu: Nếu không tìm thấy món ăn
        if (dish == null) {
            model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            // Quay lại danh sách của bài 2 (giả định mapping là /bai3/dishes)
            return "forward:/bai3/dishes";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }

    @PostMapping("/dishes")
    public String updateDish(@ModelAttribute("dish") Dish dish) {
        dishService.updateDish(dish);
        return "redirect:/bai3/dishes";
    }
}
