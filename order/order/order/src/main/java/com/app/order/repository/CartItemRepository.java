package com.app.order.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.order.model.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository< CartItem, Long> {

    public CartItem findByStudentIdAndProductId(String studentId, String productId);

    public void deleteByStudentIdAndProductId(String studentId, String productId);

    List<CartItem> findByStudentId(String studentId);

    void deleteByStudentId(String studentId);
}