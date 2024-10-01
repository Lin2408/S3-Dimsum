package com.fontys.dimsumrestaurant.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "OrderItemEntity")
public class OrderItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    private ItemEntity item;

    @ManyToOne // This establishes the many-to-one relationship with OrderEntity
    @JoinColumn(name = "order_id", nullable = false) // This column will hold the foreign key to OrderEntity
    private OrderEntity order;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "subtotal_price")
    private double subtotalPrice;


}
