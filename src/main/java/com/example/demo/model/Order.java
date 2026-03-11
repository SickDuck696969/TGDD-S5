package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String phone;
    private String address;
    private Double totalAmount;
    
    // Khởi tạo giá trị mặc định là thời gian hiện tại
    private LocalDateTime orderDate = LocalDateTime.now();

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    public Order() {}

    // Getter và Setter cho ID
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Getter và Setter cho Tên khách hàng
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    // Getter và Setter cho Số điện thoại
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    // Getter và Setter cho Địa chỉ
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    // Getter và Setter cho Tổng tiền
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    // 🌟 QUAN TRỌNG: Bổ sung Getter và Setter cho orderDate
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    // Getter và Setter cho danh sách sản phẩm trong đơn
    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}