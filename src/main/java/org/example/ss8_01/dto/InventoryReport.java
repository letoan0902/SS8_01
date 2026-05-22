package org.example.ss8_01.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryReport {

    private long totalProducts;
    private long totalQuantity;
    private double totalValue;
}
