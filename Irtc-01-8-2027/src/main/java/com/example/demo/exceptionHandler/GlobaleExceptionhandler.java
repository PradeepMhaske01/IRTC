package com.example.demo.exceptionHandler;
import com.example.demo.service.BookingServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException.BadRequest;

import com.example.demo.exception.BusNotFoundExceptionn;

import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobaleExceptionhandler {

    private final BookingServiceImpl bookingServiceImpl;

    GlobaleExceptionhandler(BookingServiceImpl bookingServiceImpl) {
        this.bookingServiceImpl = bookingServiceImpl;
    }
	@ExceptionHandler(BusNotFoundExceptionn.class)
	public ResponseEntity handleBusNotFound(BusNotFoundExceptionn ex) {

	    return new ResponseEntity(ex.getMsg(), HttpStatus.NOT_FOUND);

	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity handleException(Exception exception) {
		return new ResponseEntity("bad request",HttpStatus.BAD_REQUEST);
	}

}
