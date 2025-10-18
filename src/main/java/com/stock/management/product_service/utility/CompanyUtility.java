package com.stock.management.product_service.utility;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.stock.management.product_service.domain.Company;
import com.stock.management.product_service.dto.CompanyPayload;
import com.stock.management.product_service.dto.CompanyResponse;
import com.stock.management.product_service.exception.MandatoryParamsMissing;
import com.stock.management.product_service.repository.CompanyRepository;


@Component
public class CompanyUtility {
	
	@Autowired
	CompanyRepository companyRepository;
	
	public Company getCompany(CompanyPayload companyPayload, Long id) {
		Company company = null;
		if(id==null) {
			company = new Company();
			validateCompanyPayload(companyPayload);
			company.setCreatedAt(LocalDateTime.now());
		}else {
			company = companyRepository.findById(id).orElseThrow();
			company.setUpdatedAt(LocalDateTime.now());
		}
		
		if(StringUtils.isNotBlank(companyPayload.getCompanyName())) {
			company.setCompanyName(companyPayload.getCompanyName());
		}
		
		if(StringUtils.isNotBlank(companyPayload.getEmail())) {
			company.setEmail(companyPayload.getEmail());
		}
		
		if(StringUtils.isNotBlank(companyPayload.getAddress())) {
			company.setAddress(companyPayload.getAddress());
		}
		if(StringUtils.isNotBlank(companyPayload.getPhoneNumber())) {
			company.setPhoneNumber(companyPayload.getPhoneNumber());
		}
		
		return company;
	}
	
	private void validateCompanyPayload(CompanyPayload companyPayload) {
		
		if(StringUtils.isBlank(companyPayload.getCompanyName())) {
			throw new MandatoryParamsMissing("Mandatory paramter missing","companyName");
		}
		
		if(StringUtils.isBlank(companyPayload.getAddress())) {
			throw new MandatoryParamsMissing("Mandatory paramter missing", "address");
		}
		
		if(StringUtils.isBlank(companyPayload.getEmail())) {
			throw new MandatoryParamsMissing("Mandatory paramter missing", "email");
		}
		
		if(StringUtils.isBlank(companyPayload.getPhoneNumber())) {
			throw new MandatoryParamsMissing("Mandatory paramter missing", "phoneNumber");
		}
	}

	public CompanyResponse getCompnayResponse(Company company) {
		CompanyResponse companyResponse = new CompanyResponse();
		companyResponse.setCompanyId(company.getCompanyId());
		companyResponse.setCompanyName(company.getCompanyName());
		companyResponse.setAddress(company.getAddress());
		companyResponse.setEmail(company.getEmail());
		companyResponse.setPhoneNumber(company.getPhoneNumber());
		companyResponse.setCreatedAt(company.getCreatedAt());
		companyResponse.setUpdatedAt(company.getUpdatedAt());
		return companyResponse;
	}

	public List<CompanyResponse> getCompanyResponses(List<Company> companies) {
		List<CompanyResponse> companyResponses = companies.stream().map(e->getCompnayResponse(e)).collect(Collectors.toList());
		return companyResponses;
	}

} 
