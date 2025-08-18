package com.lenbite.mapper;

import com.lenbite.dto.CategoryDTO;
import com.lenbite.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;

public class CategoryMapper {

    @Autowired


    public static Category toCategoryEntity(CategoryDTO categoryDTO){
        Category category=new Category();
        category.setName(categoryDTO.getName());
        return category;

    }

    public static CategoryDTO toCategoryDTO(Category category)
    {
        if(category==null){
            return null;
        }

        CategoryDTO categoryDTO=new CategoryDTO();

        categoryDTO.setId(category.getId());
        categoryDTO.setName(category.getName());
        categoryDTO.setProducts(category.getProducts()
                .stream().map(ProductMapper::toProdcutDTO).toList());
        return categoryDTO;

    }
}
