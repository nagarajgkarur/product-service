package com.stock.management.product_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stock.management.product_service.domain.Company;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

}
