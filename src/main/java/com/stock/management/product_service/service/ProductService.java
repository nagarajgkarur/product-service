package com.stock.management.product_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.stock.management.product_service.domain.Product;
import com.stock.management.product_service.dto.ProductPayload;
import com.stock.management.product_service.dto.ProductResponseEntity;
import com.stock.management.product_service.exception.ResourceNotFoundException;
import com.stock.management.product_service.repository.ProductRepository;
import com.stock.management.product_service.utility.ProductUtility;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	ProductUtility productUtility;

	public ResponseEntity<ProductResponseEntity> getProducts(int offset,int max) {
		int maxVal = max+offset;
		Long totalCount = productRepository.count();
		if(maxVal > totalCount) {
			maxVal = Integer.parseInt(totalCount.toString());
		}
		
		if(offset>totalCount) {
			offset = 0;
			maxVal = 0;
		}
		List<Product> products = productRepository.findAll().subList(offset, maxVal);
		ProductResponseEntity productResponseEntity =  productUtility.getProductResponseEntity(products);
		productResponseEntity.setOffset(offset);
		productResponseEntity.setMax(max);
		productResponseEntity.setTotalRecords(totalCount);
		return ResponseEntity.ok(productResponseEntity);
	}

	public ResponseEntity<ProductResponseEntity> product(Long id) {
		Product product = productRepository.findById(id).orElseThrow();
		List<Product> products = new ArrayList<Product>();
		products.add(product);
		ProductResponseEntity productResponseEntity =  productUtility.getProductResponseEntity(products);
		productResponseEntity.setMax(1);
		productResponseEntity.setOffset(1);
		productResponseEntity.setTotalRecords(productRepository.count());
		return ResponseEntity.ok(productResponseEntity);
	}

	public ProductResponseEntity createProduct(ProductPayload payload) {
		Product product = productUtility.getProduct(payload,null);
		List<Product> productlist = new ArrayList<Product>();
		product = productRepository.save(product);
		productlist.add(product);
		ProductResponseEntity productResponseEntity = productUtility.getProductResponseEntity(productlist);
		return productResponseEntity;
	}

	public ProductResponseEntity updateProduct(ProductPayload payload, Long id) {
		Product product = productUtility.getProduct(payload,id);
		product = productRepository.save(product);
		List<Product> products = new ArrayList<Product>();
		ProductResponseEntity productResponseEntity =  productUtility.getProductResponseEntity(products);
		return productResponseEntity;
	}

	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
		
	}

	public ProductResponseEntity searchProduct(String partId) {
		Product product  = productRepository.searchProduct(partId);
		ProductResponseEntity productResponseEntity = null;
		if(product==null) {
			productResponseEntity = new ProductResponseEntity();
			productResponseEntity.setProducts(null);
		}else {
			List<Product> products = new ArrayList<Product>();
			products.add(product);
			productResponseEntity = productUtility.getProductResponseEntity(products);
		}
		return productResponseEntity;
	}

}
