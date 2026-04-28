package raia.edu.it210ss15b3.service;

import org.springframework.data.domain.Page;
import com.example.order.entity.Order;

public interface OrderService {

    Page<Order> getOrders(Long userId, String status, int page, int size, String sortBy, String direction);
}