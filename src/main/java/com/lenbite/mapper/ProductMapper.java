package com.lenbite.mapper;

import com.lenbite.dto.CategoryDTO;
import com.lenbite.dto.ProductDTO;
import com.lenbite.entities.Category;
import com.lenbite.entities.Product;

public class ProductMapper {

    public static ProductDTO toProdcutDTO(Product product){
     return new ProductDTO(
             product.getId(),
             product.getName(),
             product.getDescription(),
             product.getPrice(),
             product.getCategory().getId()
     );
    }

    public static Product toProductEntity(ProductDTO productDTO, Category category){

        Product product=new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(product.getPrice());
        product.setCategory(category);
        return  product;

    }
}
