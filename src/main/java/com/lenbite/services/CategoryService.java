package com.lenbite.services;

import com.lenbite.dto.CategoryDTO;
import com.lenbite.entities.Category;
import com.lenbite.mapper.CategoryMapper;
import com.lenbite.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

@Autowired
 private  CategoryRepository categoryRepository;

    @PostMapping
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category= CategoryMapper.toCategoryEntity(categoryDTO);
        category= categoryRepository.save(category);
        return CategoryMapper.toCategoryDTO(category);

    }


//    @GetMapping
//    public List<Category> getAllCategories(){
//        return categoryRepository.findAll();
//    }
//
//    @GetMapping("/{id}")
//    public Category getCategoryById(@PathVariable Long id){
//        return categoryRepository.getReferenceById(id);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteCategory(@PathVariable Long id){
//        categoryRepository.deleteById(id);
//        return "Product deleted";
//
//    }

}
