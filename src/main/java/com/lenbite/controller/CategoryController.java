package com.lenbite.controller;

import com.lenbite.dto.CategoryDTO;
import com.lenbite.services.CategoryService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity <CategoryDTO> createCategpry(@RequestBody CategoryDTO categoryDTO)
    {
        System.out.println("-----" + categoryDTO);
        return new ResponseEntity<>( categoryService.createCategory(categoryDTO), HttpStatus.CREATED);
    }
}
