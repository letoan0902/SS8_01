package org.example.ss8_01.aspect;

import lombok.RequiredArgsConstructor;
import org.example.ss8_01.entity.InventoryLog;
import org.example.ss8_01.repository.InventoryLogRepository;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @Pointcut("execution(* org.example.ss8_01.service.ProductService.stockIn(..)) && args(sku, quantity, username, role)")
    public void stockInPointcut(String sku, int quantity, String username, String role) {}

    @Pointcut("execution(* org.example.ss8_01.service.ProductService.stockOut(..)) && args(sku, quantity, username, role)")
    public void stockOutPointcut(String sku, int quantity, String username, String role) {}

    @AfterReturning("stockInPointcut(sku, quantity, username, role)")
    public void logStockIn(String sku, int quantity, String username, String role) {
        LocalDateTime now = LocalDateTime.now();
        String detail = now + " - User: " + username + " performed STOCK_IN successfully. Quantity changed: " + quantity;
        InventoryLog log = new InventoryLog();
        log.setTimestamp(now);
        log.setUsername(username);
        log.setAction("STOCK_IN");
        log.setDetail(detail);
        inventoryLogRepository.save(log);
    }

    @AfterReturning("stockOutPointcut(sku, quantity, username, role)")
    public void logStockOut(String sku, int quantity, String username, String role) {
        LocalDateTime now = LocalDateTime.now();
        String detail = now + " - User: " + username + " performed STOCK_OUT successfully. Quantity changed: " + quantity;
        InventoryLog log = new InventoryLog();
        log.setTimestamp(now);
        log.setUsername(username);
        log.setAction("STOCK_OUT");
        log.setDetail(detail);
        inventoryLogRepository.save(log);
    }
}
