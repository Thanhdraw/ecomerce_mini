package com.cybersoft.jpabai2lan2.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateOrderRequest {

    private List<OrderItemRequest> orderItems;
}
