package com.hotel.operations.exception;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import org.springframework.web.bind.MethodArgumentNotValidException; import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(NotFoundException.class) @ResponseStatus(HttpStatus.NOT_FOUND) Map<String,String> notFound(NotFoundException e){return Map.of("error",e.getMessage());}
 @ExceptionHandler({IllegalArgumentException.class,IllegalStateException.class}) @ResponseStatus(HttpStatus.BAD_REQUEST) Map<String,String> badRequest(RuntimeException e){return Map.of("error",e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) Map<String,String> validation(MethodArgumentNotValidException e){return Map.of("error",e.getBindingResult().getFieldErrors().get(0).getField()+": "+e.getBindingResult().getFieldErrors().get(0).getDefaultMessage());}
}
