package com.cfs.E_comerce.DTO;

import lombok.*;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    // Key = productId, Value = quantity
    private Map<Long, Integer> productQuantities;

    private double totalAmount;
}