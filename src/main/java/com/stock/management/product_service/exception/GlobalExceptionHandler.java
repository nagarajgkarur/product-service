package com.stock.management.product_service.exception;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;


@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MandatoryParamsMissing.class)
	public ResponseEntity<ErrorResponseModel> badRequestException(MandatoryParamsMissing ex, WebRequest request) {
		ErrorResponseModel errorResponseModel = new ErrorResponseModel(ex.getMessage(), ex.getData(),HttpStatus.BAD_REQUEST.value());
		return ResponseEntity.badRequest().body(errorResponseModel);
				//.status(HttpStatus.BAD_REQUEST.value())
				//.body(errorResponseModel);
	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponseModel> ResourceNotFoundException(ResourceNotFoundException ex, WebRequest wr){
		ErrorResponseModel errorResponseModel = new ErrorResponseModel(ex.getMessage(), ex.getData());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseModel);
	}
	
	@ExceptionHandler(DataNotFoundException.class)
	public ResponseEntity<ErrorResponseModel> NoSuchElementException(DataNotFoundException ex, WebRequest wr){
		ErrorResponseModel errorResponseModel = new ErrorResponseModel(ex.getMessage(), ex.getData());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseModel);
	}
}
