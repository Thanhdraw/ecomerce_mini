package com.cybersoft.jpabai2lan2.dto.response;


import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItemResponse {

    private Long orderId;
    private Integer quantity;
    private BigDecimal price;
    private ProductResponse product;
}
