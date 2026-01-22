package com.company.agriculture.agriculture.repository;

import com.company.agriculture.agriculture.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // NEW: farmer mahsulotlari sotilgan itemlar
    @Query("""
    select oi from OrderItem oi
    join oi.product p
    where p.farmer.id = :farmerId
  """)
    List<OrderItem> findAllSoldItemsByFarmerId(Long farmerId);
}
