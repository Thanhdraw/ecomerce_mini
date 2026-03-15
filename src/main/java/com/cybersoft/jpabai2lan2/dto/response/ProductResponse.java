package com.cybersoft.jpabai2lan2.dto.response;


import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data

public class ProductResponse {

    private int id;
    private String name;
    private double price;

    private String categoryName;

}
