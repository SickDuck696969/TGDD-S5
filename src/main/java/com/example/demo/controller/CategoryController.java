package com.example.demo.controller;

import com.example.demo.model.Category;
import com.example.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // Hiển thị form tạo Category mới
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new Category());
        // Chỉ lấy danh mục tầng 1 để làm danh mục cha (tránh phân cấp quá sâu)
        model.addAttribute("rootCategories", categoryService.getRootCategories());
        return "category-form";
    }

    // Lưu Category
    @PostMapping("/save")
    public String saveCategory(@ModelAttribute("category") Category category, 
                               @RequestParam(value = "parentId", required = false) Integer parentId) {
        if (parentId != null) {
            Category parent = categoryService.getCategoryById(parentId);
            category.setParent(parent);
        }
        categoryService.saveCategory(category);
        return "redirect:/home";
    }
}