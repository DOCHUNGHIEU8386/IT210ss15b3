package raia.edu.it210ss15b3.controller;


import com.example.order.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.order.entity.Order;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping
    public String getOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Model model
    ) {

        Long userId = 1L; // giả lập user đăng nhập

        Page<Order> result = service.getOrders(userId, status, page, 10, sortBy, direction);

        // xử lý bẫy page vượt giới hạn
        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            result = service.getOrders(userId, status,
                    result.getTotalPages() - 1, 10, sortBy, direction);
        }

        model.addAttribute("orders", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("status", status);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "orders";
    }
}