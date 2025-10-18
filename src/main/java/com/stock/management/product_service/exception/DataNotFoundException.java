package com.stock.management.product_service.exception;

import java.util.Arrays;
import java.util.List;

public class DataNotFoundException extends RuntimeException {

	private String message;
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}


	public List<String> getData() {
		return data;
	}


	public void setData(List<String> data) {
		this.data = data;
	}


	private List<String> data;
	
	
	public DataNotFoundException(String message,String data) {
		this.message=message;
		this.data=Arrays.asList(data.split(","));
	}
	
	
}
