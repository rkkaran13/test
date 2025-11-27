package com.Mobile.globalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionController {
	@ExceptionHandler(NameNotFoundException.class)
	public ResponseEntity<Object> rest(NameNotFoundException ne)
	{
		return new ResponseEntity<Object>(ne.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
	
	@ExceptionHandler(PriceNotFoundException.class)
	public ResponseEntity<Object> rest(PriceNotFoundException nn)
	{
		return new ResponseEntity<Object>(nn.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
	
	@ExceptionHandler(WarrantyNotFoundException.class)
	public ResponseEntity<Object> rest(WarrantyNotFoundException nm)
	{
		return new ResponseEntity<Object>(nm.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
	
	@ExceptionHandler(ArithmeticException.class)
	public ResponseEntity<Object> rest(ArithmeticException nm)
	{
		return new ResponseEntity<Object>(nm.getMessage(),HttpStatus.ALREADY_REPORTED);
	} 
	
}


