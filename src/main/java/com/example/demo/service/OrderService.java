package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.CartItem;
import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.repository.OrderRepository;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductService productService;

    @Transactional
    public Order placeOrder(Order order, Collection<CartItem> cartItems) {
        double subTotal = 0;
        int totalQty = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem item : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(productService.getProductById(item.getProductId()));
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getPrice());
            
            orderItems.add(orderItem);
            subTotal += item.getPrice() * item.getQuantity();
            totalQty += item.getQuantity();
        }
        
        // Logic phí ship: Miễn phí nếu > 1 triệu và >= 2 sản phẩm, ngược lại 30k
        double shipFee = (subTotal > 1000000 && totalQty >= 2) ? 0 : 30000;
        
        order.setItems(orderItems);
        order.setTotalAmount(subTotal + shipFee);
        order.setOrderDate(LocalDateTime.now());
        
        // Lưu và trả về đơn hàng đã có ID từ Database
        return orderRepository.save(order);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
}