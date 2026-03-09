package com.cfs.E_comerce.DTO;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {

    private Long orderId;
    private Long userId;
    private String userName;
    private double totalPrice;
    private String status;
    private LocalDateTime orderDate;
    private List<OrderItemDTO> orderItems;
}