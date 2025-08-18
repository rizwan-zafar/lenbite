package com.lenbite.services;

import com.lenbite.dto.ProductDTO;
import com.lenbite.mapper.ProductMapper;
import com.lenbite.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
}
