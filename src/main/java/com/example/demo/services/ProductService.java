package com.example.demo.services;

import java.util.List;

import com.example.demo.dto.ProductRequestDto;
import com.example.demo.dto.ProductResponseDto;

public interface ProductService {
	
	List<ProductResponseDto>getAllProducts();
	List<ProductResponseDto>getProductFilterByPrice(Integer min,Integer max);
	ProductResponseDto getProductById(Long id);
	ProductResponseDto addProduct(ProductRequestDto product);
	
	ProductResponseDto updateProduct(ProductRequestDto product);
	
	ProductResponseDto deleteProduct(ProductRequestDto product);
	
}
