package com.fontys.dimsumrestaurant.business;

import com.fontys.dimsumrestaurant.business.DTO.OrderResponse;
import com.fontys.dimsumrestaurant.business.DTO.OrderRequest;
import com.fontys.dimsumrestaurant.domain.Status;

import java.math.BigDecimal;
import java.util.List;

public interface OrderUseCase {
    List<OrderResponse> getAllOrders();

    OrderResponse CreateOrder(OrderRequest request);

    List<OrderResponse> getOrdersByID(long userid);

    OrderResponse UpdateStatus(long orderId,Status status);

    BigDecimal getTotalSalesInLastThreeMonths();

    BigDecimal getTotalSalesByUserId(long userId);

    BigDecimal getAverageOrderValue();

    List<Object[]> getTotalOrderAmountPerUserByCategory(long categoryId);

}
