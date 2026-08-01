package com.example.demo.exception;

import org.springframework.http.HttpStatus;



public class BusNotFoundExceptionn extends RuntimeException {

	private String msg;
	private HttpStatus httpStatus;
    public BusNotFoundExceptionn(String message,HttpStatus httpStatus) {
       super();
       this.msg=msg;
       this.httpStatus=httpStatus;
    }
    public String getMsg() {
    	return msg;
    }
    public HttpStatus  getHttpStatus() {
    	   return httpStatus;
    }

}