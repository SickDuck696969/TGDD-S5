package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // 1. Lấy tất cả sản phẩm thuộc một danh mục cụ thể (ví dụ: Lấy tất cả Laptop)
    List<Product> findByCategoryId(Integer categoryId);

    // 2. Tìm kiếm sản phẩm theo tên (Phục vụ cho ô tìm kiếm trên header)
    // Containing: Tìm chứa từ khóa (giống LIKE %keyword% trong SQL)
    // IgnoreCase: Không phân biệt hoa/thường
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // 3. Lấy sản phẩm dựa vào đường dẫn tĩnh (ví dụ: /product/iphone-15-pro)
    Product findBySlug(String slug);
    
    // 4. Lấy danh sách sản phẩm đang được bán (isActive = true)
    List<Product> findByIsActiveTrue();
}