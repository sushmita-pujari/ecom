package com.example.demo.serviceimpl;

import java.util.List;

import com.example.demo.dto.ProductRequestDto;
import com.example.demo.dto.ProductResponseDto;
import com.example.demo.entities.Product;
import com.example.demo.repo.BrandRepo;
import com.example.demo.repo.ProductRepo;
import com.example.demo.services.ProductService;

public class ProductServiceImpl implements ProductService {

	ProductRepo productRepo;
	BrandRepo brandRepo;
	
	public ProductServiceImpl(ProductRepo productRepo,BrandRepo brandRepo) {
		this.productRepo = productRepo;
		this.brandRepo = brandRepo;
	}
	
	
	@Override
	public List<ProductResponseDto> getAllProducts() {
		List<Product> products = productRepo.findAll();
		return products.stream().map(this::mapToDto).toList();
	}

	@Override
	public List<ProductResponseDto> getProductFilterByPrice(Integer min, Integer max) {
		List<Product> products = productRepo.findByPriceBetween(min,max);
		return products.stream().map(this::mapToDto).toList();
	}

	@Override
	public ProductResponseDto getProductById(Long id) {
		Product product = productRepo.findById(id).orElseThrow(()->new RuntimeException("Product with id" +id+ " not Found! "));
		return null;
	}

	@Override
	public ProductResponseDto addProduct(ProductRequestDto productDto) {
		Product product = new Product();
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		
		Product savedProduct = productRepo.save(product);
		return mapToDto(savedProduct);
	}
	
	private ProductResponseDto mapToDto(Product product) {
		ProductResponseDto resDto = new ProductResponseDto();
		resDto.setId(product.getId());
		resDto.setName(product.getName());
		resDto.setPrice(product.getPrice());
		return resDto;
	}


	@Override
	public ProductResponseDto updateProduct(ProductRequestDto product) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public ProductResponseDto deleteProduct(ProductRequestDto product) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
