package com.smartclinic.controller;
import com.smartclinic.service.AuthService; import jakarta.validation.Valid; import jakarta.validation.constraints.*;
import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password,String role){}
 private final AuthService auth; public AuthController(AuthService a){auth=a;}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest r){
  try{return ResponseEntity.ok(Map.of("success",true,"data",auth.login(r.email(),r.password(),r.role())));}
  catch(IllegalArgumentException e){return ResponseEntity.status(401).body(Map.of("success",false,"message",e.getMessage()));}
 }
}
