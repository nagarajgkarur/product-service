package com.stock.management.product_service.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stock.management.product_service.dto.ProductPayload;
import com.stock.management.product_service.dto.ProductResponseEntity;
import com.stock.management.product_service.service.ProductService;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {
	
	@Autowired
	ProductService productService;

	@GetMapping("")
	public ResponseEntity<ProductResponseEntity> getProducts(@RequestParam(defaultValue = "0") int offset, 
			@RequestParam(defaultValue = "2") int max) {
		return productService.getProducts(offset,max);
	}
	
	@GetMapping("/{id}") 
	public ResponseEntity<ProductResponseEntity> getProduct(@PathVariable Long id) {
		return productService.product(id);
	}
	
	@GetMapping("/search")
	public ResponseEntity<ProductResponseEntity> searchProduct(@RequestParam(required=false) String partId){
		ProductResponseEntity  productResponseEntity = productService.searchProduct(partId);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(productResponseEntity);
	}
	@PostMapping("")
	public ResponseEntity<ProductResponseEntity> createProduct(@RequestBody ProductPayload payload) {
		ProductResponseEntity productResponseEntity = productService.createProduct(payload);
		return ResponseEntity.status(HttpStatus.CREATED.value()).body(productResponseEntity);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ProductResponseEntity> updateProduct(@RequestBody ProductPayload payload, @PathVariable Long id) {
		ProductResponseEntity productResponseEntity = productService.updateProduct(payload,id);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(productResponseEntity);
	}
	
	@DeleteMapping("/{id}")
	public void deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
	}
	
}
