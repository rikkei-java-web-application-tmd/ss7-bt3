package com.form.bt3.controller;

import com.form.bt3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.*;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String addFood(
            @ModelAttribute Food food,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "food-add";
        }

        String fileName = file.getOriginalFilename();
        assert fileName != null;
        if (!fileName.endsWith(".jpg") && !fileName.endsWith(".png") && !fileName.endsWith(".jpeg")) {
            model.addAttribute("error", "Chỉ chấp nhận file ảnh!");
            return "food-add";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá phải >= 0!");
            return "food-add";
        }

        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = uploadDir + fileName;
            file.transferTo(new File(filePath));

            food.setImagePath(filePath);

            foodList.add(food);

            System.out.println("Da them: " + food.getName());
            System.out.println("Tong mon: " + foodList.size());

        } catch (Exception e) {
            model.addAttribute("error", "Upload lỗi!");
            return "food-add";
        }

        return "redirect:/merchant/food/add";
    }
}
