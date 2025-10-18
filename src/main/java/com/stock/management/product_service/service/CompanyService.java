package com.stock.management.product_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stock.management.product_service.domain.Company;
import com.stock.management.product_service.dto.CompanyPayload;
import com.stock.management.product_service.dto.CompanyResponse;
import com.stock.management.product_service.dto.CompanyResponseEntity;
import com.stock.management.product_service.repository.CompanyRepository;
import com.stock.management.product_service.utility.CompanyUtility;

@Service
public class CompanyService {
	@Autowired
	CompanyRepository companyRepository;
	
	@Autowired
	CompanyUtility companyUtility;

	public CompanyResponseEntity getCompanies(int offset, int max) {
		Long totalCount = companyRepository.count();
		int maxVal = max+offset;
		if(maxVal > totalCount) {
			maxVal = Integer.parseInt(totalCount.toString());
		}
		if(offset>totalCount) {
			offset = 0;
			maxVal = 0;
		}
		List<Company> companies =  companyRepository.findAll().subList(offset, max);
		List<CompanyResponse> companyResponses = companyUtility.getCompanyResponses(companies);
		CompanyResponseEntity companyResponseEntity = new CompanyResponseEntity();
		companyResponseEntity.setCompanyResponses(companyResponses);
		companyResponseEntity.setOffset(offset);
		companyResponseEntity.setMax(maxVal);
		companyResponseEntity.setTotalRecords(Integer.parseInt(totalCount.toString()));
		return companyResponseEntity;
	}

	public CompanyResponseEntity getCompany(Long companyId) {
		Company company= companyRepository.findById(companyId).orElseThrow();
		List<Company> companies = new ArrayList<Company>();
		companies.add(company);
		List<CompanyResponse> companyResponses = companyUtility.getCompanyResponses(companies);
		CompanyResponseEntity companyResponseEntity = new CompanyResponseEntity();
		companyResponseEntity.setCompanyResponses(companyResponses);
		companyResponseEntity.setMax(0);
		companyResponseEntity.setOffset(0);
		return companyResponseEntity;
	}

	public CompanyResponseEntity createCompany(CompanyPayload companyPayload) {
		Company company = companyUtility.getCompany(companyPayload, null);
		company = companyRepository.save(company);
		List<Company> companies = new ArrayList<Company>();
		companies.add(company);
		List<CompanyResponse> companyResponses = companyUtility.getCompanyResponses(companies);
		CompanyResponseEntity companyResponseEntity = new CompanyResponseEntity();
		companyResponseEntity.setCompanyResponses(companyResponses);
		return companyResponseEntity;
	}

	public CompanyResponseEntity updateCompany(CompanyPayload companyPayload, Long id) {
		Company company = companyUtility.getCompany(companyPayload, id);
		company = companyRepository.save(company);
		CompanyResponse companyResponse = companyUtility.getCompnayResponse(company);
		List<CompanyResponse> companyResponses = new ArrayList<CompanyResponse>();
		companyResponses.add(companyResponse);
		CompanyResponseEntity companyResponseEntity = new CompanyResponseEntity();
		companyResponseEntity.setCompanyResponses(companyResponses);
		return companyResponseEntity;
	}

}
