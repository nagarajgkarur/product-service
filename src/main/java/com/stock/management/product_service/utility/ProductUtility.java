package com.stock.management.product_service.utility;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Component;

import com.stock.management.product_service.domain.Company;
import com.stock.management.product_service.domain.Product;
import com.stock.management.product_service.dto.ProductPayload;
import com.stock.management.product_service.dto.ProductResponse;
import com.stock.management.product_service.dto.ProductResponseEntity;
import com.stock.management.product_service.exception.DataNotFoundException;
import com.stock.management.product_service.exception.MandatoryParamsMissing;
import com.stock.management.product_service.repository.CompanyRepository;
import com.stock.management.product_service.repository.ProductRepository;

@Component
public class ProductUtility {
	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	CompanyRepository companyRepository;

	public Product getProduct(ProductPayload payload,Long id) {
		Product product = null;
		if(id != null) {
			product = productRepository.findById(id).orElseThrow();
		}else {
			product = new Product();
			validatePayload(payload);
			product.setCreatedAt(LocalDateTime.now());
		}
		if(payload.getCompanyId() != null) {
			Company company = companyRepository.findById(payload.getCompanyId()).orElse(null);
			if(company == null) {
				throw new DataNotFoundException("Invalid mandatory parameter","companyId");
			}
			product.setCompany(company);
		}
		
		if(StringUtils.isNotBlank(payload.getPartDescription())) {
			product.setPartDescription(payload.getPartDescription());
		}
		
		if(StringUtils.isNotBlank(payload.getPartId())) {
			product.setPartId(payload.getPartId());
		}
		
		if(StringUtils.isNotBlank(payload.getPartName())) {
			product.setPartName(payload.getPartName());
		}
		return product;
	}

	private void validatePayload(ProductPayload payload) throws MandatoryParamsMissing {
		if(StringUtils.isEmpty(payload.getPartId())) {
			throw new MandatoryParamsMissing("Mandatory paramenter missing","partId");
		}
		
		if(StringUtils.isBlank(payload.getPartName())) {
			throw new MandatoryParamsMissing("Mandatory parameter missing", "partName");
		}
		
		if(payload.getCompanyId() == null) {
			throw new MandatoryParamsMissing("Mandatory parameter missing", "companyId");
		}
		
	}

	public ProductResponseEntity getProductResponseEntity(List<Product> products) {
		ProductResponseEntity productResponseEntity = new ProductResponseEntity();
		List<ProductResponse> productResponses = getProductResponses(products);
		productResponseEntity.setProducts(productResponses);
		return productResponseEntity;
	}

	private List<ProductResponse> getProductResponses(List<Product> products) {
		List<ProductResponse> productResponses = products.stream().map(e->getProductResponse(e)).collect(Collectors.toList());
		return productResponses;
	}
	
	private ProductResponse getProductResponse(Product product) {
		ProductResponse productResponse = new ProductResponse();
		productResponse.setPartId(product.getPartId());
		productResponse.setPartName(product.getPartName());
		productResponse.setPartDescription(product.getPartDescription());
		productResponse.setId(product.getId());
		Company company = product.getCompany();
		productResponse.setCompanyId(company != null ? company.getCompanyId() : null);
		productResponse.setCompanyName(company != null ? company.getCompanyName() :  null);
		productResponse.setCreatedAt(product.getCreatedAt());
		productResponse.setUpdatedAt(product.getUpdatedAt());
		return productResponse;
	}
}
