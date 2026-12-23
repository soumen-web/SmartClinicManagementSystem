package com.smartclinic.controller;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<?> validation(MethodArgumentNotValidException e){
  return ResponseEntity.badRequest().body(Map.of("success",false,"message","Validation failed"));
 }
 @ExceptionHandler(Exception.class) public ResponseEntity<?> general(Exception e){
  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("success",false,"message","Unexpected server error"));
 }
}
