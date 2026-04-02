package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Product;
import java.util.List;


public interface ProductRepo extends JpaRepository<Product, Long>{
	List<Product> findByPriceBetween(int first, int second);

}
