package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.OrderUseCase;
import com.fontys.dimsumrestaurant.business.DTO.OrderRequest;
import com.fontys.dimsumrestaurant.business.DTO.OrderResponse;
import com.fontys.dimsumrestaurant.domain.Status;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Console;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@RestController
@RequestMapping("/orders")
@AllArgsConstructor
public class OrderController {
    private final OrderUseCase orderUseCase;

    @PostMapping
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<OrderResponse> createOrder(@RequestBody @Valid OrderRequest request) {
        OrderResponse response = orderUseCase.CreateOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{userId}")
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<List<OrderResponse>> getOrdersByUserId(@PathVariable long userId) {
        List<OrderResponse> orders = orderUseCase.getOrdersByID(userId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        return ResponseEntity.ok(orderUseCase.getAllOrders());
    }

    @PutMapping("/{orderId}/status")
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<OrderResponse> updateOrderStatus(@PathVariable long orderId, @RequestParam Status status) {
        OrderResponse response = orderUseCase.UpdateStatus(orderId, status);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/totalSales")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<BigDecimal> getTotalSalesLastThreeMonths() {
        BigDecimal totalSales = orderUseCase.getTotalSalesInLastThreeMonths();
        return ResponseEntity.ok(totalSales);
    }

    @GetMapping("/totalSales/{userId}")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<BigDecimal> getTotalSalesForUser(@PathVariable long userId) {
        BigDecimal totalSales = orderUseCase.getTotalSalesByUserId(userId);
        return ResponseEntity.ok(totalSales);
    }




    @GetMapping("/averageOrderValue")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<BigDecimal> getAverageOrderValue() {
        BigDecimal averageOrderValue = orderUseCase.getAverageOrderValue();
        return ResponseEntity.ok(averageOrderValue);
    }

    @GetMapping("/totalOrderAmountPerUser/{categoryId}")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<List<Object[]>> getTotalOrderAmountPerUserByCategory(@PathVariable long categoryId) {
        List<Object[]> totalOrderAmounts = orderUseCase.getTotalOrderAmountPerUserByCategory(categoryId);
        return ResponseEntity.ok(totalOrderAmounts);
    }


}
