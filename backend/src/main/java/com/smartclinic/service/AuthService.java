package com.smartclinic.service;
import com.smartclinic.model.User; import com.smartclinic.repository.UserRepository; import com.smartclinic.security.TokenService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.stereotype.Service;
import java.util.Map;
@Service
public class AuthService {
 private final UserRepository users; private final TokenService tokens; private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
 public AuthService(UserRepository u,TokenService t){users=u;tokens=t;}
 public Map<String,Object> login(String email,String password,String requestedRole){
  User u=users.findByEmail(email).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
  // Demo accounts in the SQL seed should be replaced with BCrypt hashes generated locally.
  if(!u.isActive()||!encoder.matches(password,u.getPasswordHash())) throw new IllegalArgumentException("Invalid email or password");
  if(requestedRole!=null&&!requestedRole.equalsIgnoreCase(u.getRole().name())) throw new IllegalArgumentException("Role mismatch");
  return Map.of("token",tokens.generateToken(u.getEmail(),u.getRole().name()),"role",u.getRole().name(),"email",u.getEmail());
 }
}
