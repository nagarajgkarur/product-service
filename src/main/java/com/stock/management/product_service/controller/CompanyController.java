package com.stock.management.product_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stock.management.product_service.dto.CompanyPayload;
import com.stock.management.product_service.dto.CompanyResponseEntity;
import com.stock.management.product_service.service.CompanyService;


@RestController
@RequestMapping("/api/v1/company")
public class CompanyController {
	
	@Autowired
	CompanyService companyService;
	
	
	@GetMapping("")
	public ResponseEntity<CompanyResponseEntity> getCompanies(@RequestParam(defaultValue = "0") int offset, 
			@RequestParam(defaultValue = "5") int max){
		CompanyResponseEntity companyResponseEntity =  companyService.getCompanies(offset,max);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(companyResponseEntity);
	}
	
	@GetMapping("/{companyId}")
	public ResponseEntity<CompanyResponseEntity> getCompany(@PathVariable Long companyId){
		CompanyResponseEntity companyResponseEntity =  companyService.getCompany(companyId);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(companyResponseEntity);
	}
	
	@PostMapping("")
	public ResponseEntity<CompanyResponseEntity> createCompany(@RequestBody CompanyPayload companyPayload){
		CompanyResponseEntity companyResponseEntity = companyService.createCompany(companyPayload);
		return ResponseEntity.status(HttpStatus.CREATED).body(companyResponseEntity);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CompanyResponseEntity> updateCompany(@RequestBody CompanyPayload companyPayload,Long id){
		CompanyResponseEntity  companyResponseEntity = companyService.updateCompany(companyPayload,id);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(companyResponseEntity);
	}

}
