package org.example.ss8_01.service;

import lombok.RequiredArgsConstructor;
import org.example.ss8_01.dto.InventoryReport;
import org.example.ss8_01.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Product with SKU " + sku + " not found");
        }
    }

    @Transactional
    public void stockOut(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Stock out failed for SKU " + sku + ". Product not found or insufficient quantity.");
        }
    }

    public InventoryReport inspectInventory(String username, String role) {
        long totalProducts = productRepository.count();
        long totalQuantity = productRepository.sumTotalQuantity();
        double totalValue = productRepository.sumTotalValue();
        return new InventoryReport(totalProducts, totalQuantity, totalValue);
    }

    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product with ID " + id + " not found");
        }
        productRepository.deleteById(id);
    }
}
