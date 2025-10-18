package com.stock.management.product_service.exception;

import java.util.Arrays;
import java.util.List;

public class MandatoryParamsMissing extends RuntimeException {
	
	private final String message;
	private final List<String> data;
	
	
	public MandatoryParamsMissing(String message, String data) {
		this.message = message;
		this.data = Arrays.asList(data.split(","));
	}


	public String getMessage() {
		return message;
	}


	public List<String> getData() {
		return data;
	}
	
	
}
