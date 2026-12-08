package com.in28minutes.rest.webservices.restfulwebservices.exception;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.in28minutes.rest.webservices.restfulwebservices.user.UserNotFoundException;

import io.micrometer.common.lang.Nullable;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.stream.Collectors;


@ControllerAdvice 
public class CustomizedREsponseEntityException extends ResponseEntityExceptionHandler {
    

    @ExceptionHandler (Exception.class)
    public final ResponseEntity<ErrorDetails> handleAllException(Exception ex, WebRequest request){
        System.out.println("Estamos pasando aqui !!!!!!! " );
        ErrorDetails errorDetails = new ErrorDetails(LocalDateTime.now(), ex.getMessage(), request.getDescription(false));

        System.out.println("UserNotFoundException: " +ex.getMessage());   

        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR );
    }
    
    @ExceptionHandler (UserNotFoundException.class)
    public final ResponseEntity<ErrorDetails> userNotFoundException(UserNotFoundException ex, WebRequest request){
        System.out.println("Estamos pasando aqui 2222222222 !!!!!!! " );
     ErrorDetails errorDetails 
     = new ErrorDetails( LocalDateTime.now(), ex.getMessage(), request.getDescription(false)); 
   
     
 return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND );
    }

   @Override 
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {                

                System.out.println("Estamos pasando aqui 3333333333 !!!!!!! " );

                System.out.println("errores: " + ex.getAllErrors());
                //Esta solucion la aporto deepseek
               String errores = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
            .collect(Collectors.joining(" | "));

                  ErrorDetails errorDetails 
     = new ErrorDetails( LocalDateTime.now(), errores, request.getDescription(false)); 
            

		return new ResponseEntity(errorDetails, HttpStatus.BAD_REQUEST);
	}



}
