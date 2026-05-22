package org.example.ss8_01.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ss8_01.dto.InventoryReport;
import org.example.ss8_01.dto.StockRequest;
import org.example.ss8_01.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {
        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock in successful for SKU: " + request.getSku());
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {
        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock out successful for SKU: " + request.getSku());
    }

    @GetMapping("/inspect")
    public ResponseEntity<InventoryReport> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        InventoryReport report = productService.inspectInventory(username, role);
        return ResponseEntity.ok(report);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Product with ID " + id + " has been deleted.");
    }
}
