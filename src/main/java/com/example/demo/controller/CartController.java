package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.model.CartItem;
import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new HashMap<>();
        
        // Gửi danh sách sản phẩm xuống để Thymeleaf kiểm tra rỗng
        model.addAttribute("cartItems", cart.values());
        return "cart";
    }

    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable Integer id, HttpSession session) {
        Product p = productService.getProductById(id);
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new HashMap<>();

        if (cart.containsKey(id)) {
            cart.get(id).setQuantity(cart.get(id).getQuantity() + 1);
        } else {
            cart.put(id, new CartItem(id, p.getName(), p.getImageUrl(), p.getPrice(), 1));
        }
        session.setAttribute("cart", cart);
        return "redirect:/cart";
    }

    // API cập nhật số lượng dùng cho AJAX
    @PostMapping("/update/{id}")
    @ResponseBody
    public ResponseEntity<?> updateQuantity(@PathVariable Integer id, @RequestParam Integer quantity, HttpSession session) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart != null && cart.containsKey(id)) {
            if (quantity <= 0) {
                cart.remove(id);
            } else {
                cart.get(id).setQuantity(quantity);
            }
            session.setAttribute("cart", cart);
        }
        return ResponseEntity.ok().build();
    }
}