package com.ddugky.SecurtiyConfig.JwtHelper;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;

public class HandledException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private HttpStatus code;
	List<FieldError> errors;

	public HandledException(HttpStatus code, String message) {

		super(message);
		this.setCode(code);
	}

	public HandledException(HttpStatus code, List<FieldError> errors) {

		super();
		this.setCode(code);
		this.setErrors(errors);
	}

	public HttpStatus getCode() {
		return code;
	}

	public void setCode(HttpStatus code) {
		this.code = code;
	}

	public List<FieldError> getErrors() {
		return errors;
	}

	public void setErrors(List<FieldError> errors) {
		this.errors = errors;
	}

}
