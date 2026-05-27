package com.re.ss4.entity;

import lombok.*;

@Data
@NoArgsConstructor @AllArgsConstructor
public class Order {
    private String orderId;
    private String customerName;
    private String address;
    private String productId;
    private int quantity;
}
