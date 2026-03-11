package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    // Lắng nghe cả 2 đường dẫn: trang chủ (/) và (/home)
    @GetMapping({"/", "/home"})
    public String showHomePage(Model model) {
        // Lấy dữ liệu từ Database đưa lên giao diện
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("categories", categoryService.getAllCategories());
        
        // Trả về đúng tên file HTML bạn đã đặt trong thư mục templates
        return "home"; 
    }
}