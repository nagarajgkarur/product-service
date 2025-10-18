package com.stock.management.product_service.exception;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponseModel {
	
	private int code;
	private String type;
	private String message;
	private List<String> data;
	
	public ErrorResponseModel(String message,List<String> data){
		this.message=message;
		this.data=data;
	}
	
	public ErrorResponseModel(String message,List<String> data,int code){
		this.message=message;
		this.data=data;
		this.code=code;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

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
	
	

}
