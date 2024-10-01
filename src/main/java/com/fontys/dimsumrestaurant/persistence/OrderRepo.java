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
//    List<OrderEntity> findByuserid(long userid);
//    OrderEntity findByuseridAndStatus(long userid, Status UNPAID);
//
//    @Query("SELECT SUM(o.totalPrice) FROM OrderEntity o WHERE o.orderDate >= :startDate AND o.orderDate <= :endDate")
//    BigDecimal getTotalSalesInDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

}
