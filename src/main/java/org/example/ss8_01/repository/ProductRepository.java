package org.example.ss8_01.repository;

import org.example.ss8_01.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int stockIn(@Param("sku") String sku, @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku AND p.quantity >= :quantity")
    int stockOut(@Param("sku") String sku, @Param("quantity") int quantity);

    @Query("SELECT COALESCE(SUM(p.quantity), 0) FROM Product p")
    long sumTotalQuantity();

    @Query("SELECT COALESCE(SUM(p.quantity * p.price), 0) FROM Product p")
    double sumTotalValue();
}
