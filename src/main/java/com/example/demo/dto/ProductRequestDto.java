package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class ProductRequestDto {
	@NotNull(message = "Name can't be null!")
	private String name;
	@Min(value = 0,message = "the price can't be less then zero(0)")
	private Double price;
	private Long brandId;  
	
}
