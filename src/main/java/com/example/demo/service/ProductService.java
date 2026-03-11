package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // 1. Lấy toàn bộ danh sách sản phẩm
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. Lấy chi tiết một sản phẩm theo ID
    public Product getProductById(Integer id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        // Trả về sản phẩm nếu tìm thấy, ngược lại trả về null
        return optionalProduct.orElse(null); 
    }

    // 3. Thêm mới hoặc Cập nhật sản phẩm
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // 4. Xóa sản phẩm theo ID
    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }

    // 5. Lấy danh sách sản phẩm theo ID Danh mục
    public List<Product> getProductsByCategory(Integer categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    // 6. Tìm kiếm sản phẩm theo tên
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }
}