package com.stock.management.product_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.stock.management.product_service.domain.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

	@Query("SELECT p FROM Product p where (:partId is not NULL and p.partId = :partId)")
	Product searchProduct(String partId);

}
