package com.fontys.dimsumrestaurant.persistence;

import com.fontys.dimsumrestaurant.domain.Status;
import com.fontys.dimsumrestaurant.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public interface OrderRepo extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByuser_Id(long userid);
    @Query("SELECT SUM(o.totalPrice) FROM OrderEntity o WHERE o.orderDate >= :startDate AND o.orderDate <= :endDate")
    BigDecimal getTotalSalesInDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    @Query("SELECT SUM(o.totalPrice) FROM OrderEntity o WHERE o.user.id = :userId")
    BigDecimal getTotalSalesByUserId(@Param("userId") long userId);

    @Query("SELECT AVG(o.totalPrice) FROM OrderEntity o")
    BigDecimal getAverageOrderValue();

    @Query("SELECT o.user.id, SUM(oi.subtotalPrice) " +
            "FROM OrderEntity o " +
            "JOIN o.orderItems oi " +
            "JOIN oi.item i " +
            "JOIN i.category c " +
            "WHERE c.id = :categoryId " +
            "GROUP BY o.user.id")
    List<Object[]> getTotalOrderAmountPerUserByCategory(@Param("categoryId") long categoryId);



}
