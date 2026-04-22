package com.restaurant.bai3.controller;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bai3")
public class DishController {
    @GetMapping("/dishes")
    public String ListDishes(Model model){
        List<Dish> dishList = new ArrayList<>();

        // mock data
        dishList.add(new Dish(1L,"Cá hồi nướng Tây Bắc",250000.0,true));
        dishList.add(new Dish(2L,"Bò Wagyu sốt vang",1200000.0,false));
        dishList.add(new Dish(3L,"Salad ức gà",85000.0,true));
        dishList.add(new Dish(4L, "Súp nấm bào ngư", 45000.0, false));

        // truyền sang view
        model.addAttribute("dishes",dishList);
        return "dish-list";
    }
}
