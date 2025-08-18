package com.lenbite.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long Id;
    private String name;
    private String Description;
    private Double price;
    private Long categoryId;
}
