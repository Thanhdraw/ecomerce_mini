package com.cybersoft.jpabai2lan2.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CategoryResponse {

    private int id;
    private String name;

    private List<ProductResponse> products;
}
