package com.example.demo.controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Product;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;


@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // 🌟 THÊM DÒNG NÀY: Gọi CategoryService vào
    @Autowired
    private CategoryService categoryService;

    @GetMapping
public String listProducts(Model model) {
    model.addAttribute("products", productService.getAllProducts());
    model.addAttribute("categories", categoryService.getAllCategories()); // <--- Thêm dòng này
    return "home.index"; // <--- Trả về đúng tên file của bạn
}

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        // 🌟 THÊM DÒNG NÀY: Gửi danh sách Category sang View
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product-form";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product, 
                              @RequestParam("imageFile") MultipartFile multipartFile) throws IOException {
        
        // Kiểm tra xem người dùng có chọn file ảnh nào không
        if (!multipartFile.isEmpty()) {
            // Lấy tên file gốc (Ví dụ: iphone-15.jpg)
            String fileName = StringUtils.cleanPath(multipartFile.getOriginalFilename());
            
            // Lưu đường dẫn ảnh vào Database
            product.setImageUrl("/images/" + fileName);
            
            // Đường dẫn tới thư mục lưu ảnh trong dự án
            String uploadDir = "src/main/resources/static/images/";
            Path uploadPath = Paths.get(uploadDir);
            
            // Nếu thư mục images chưa tồn tại thì tự động tạo mới
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            
            // Copy file ảnh từ form vào thư mục của dự án
            try (InputStream inputStream = multipartFile.getInputStream()) {
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException ioe) {
                throw new IOException("Không thể lưu file ảnh: " + fileName, ioe);
            }
        }
        
        // Lưu thông tin sản phẩm vào Database
        productService.saveProduct(product);
        
        return "redirect:/home";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Product product = productService.getProductById(id);
        if (product != null) {
            model.addAttribute("product", product);
            // 🌟 THÊM DÒNG NÀY: Gửi danh sách Category sang View
            model.addAttribute("categories", categoryService.getAllCategories());
            return "product-form";
        }
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Integer id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}