package raia.edu.it210ss15b3.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String status; // "DELIVERING", "CANCELLED", ...

    private Double totalAmount;

    private LocalDateTime createdAt;

    // getter/setter
}