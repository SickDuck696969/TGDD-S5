package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.CartItem;
import com.example.demo.model.Order;
import com.example.demo.service.OrderService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public String checkout(@ModelAttribute Order order, HttpSession session) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) return "redirect:/home";

        // 1. Lưu đơn hàng và nhận lại đối tượng đã có ID
        Order savedOrder = orderService.placeOrder(order, cart.values());
        
        // 2. Xóa giỏ hàng sau khi đặt xong
        session.removeAttribute("cart");
        
        // 3. Chuyển hướng sang trang thành công
        return "redirect:/order/success/" + savedOrder.getId();
    }

    @GetMapping("/success/{id}")
    public String showSuccess(@PathVariable Long id, Model model) {
        Order order = orderService.getOrderById(id);
        if (order == null) return "redirect:/home";
        
        model.addAttribute("order", order);
        // Tính điểm tích lũy: 10.000đ = 1 điểm
        model.addAttribute("points", (int) Math.floor(order.getTotalAmount() / 10000));
        
        return "success";
    }
}