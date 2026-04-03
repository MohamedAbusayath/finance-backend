package com.finance.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    @ResponseStatus(HttpStatus.BAD_REQUEST)
	    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
	        Map<String, String> map = new HashMap<>();
	        ex.getBindingResult().getFieldErrors().forEach(e ->
	            map.put(e.getField(), e.getDefaultMessage()));
	        return map;
	    }
	 
	 @ExceptionHandler(Exception.class)
	    @ResponseStatus(HttpStatus.BAD_REQUEST)
	    public String err(Exception n) {
	    	
	    	return n.getMessage();
	    }
	    

  
}