package com.smartclinic.security;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;
import java.util.Optional;
@Component
public class RequestAuth {
 private final TokenService tokens;
 public RequestAuth(TokenService tokens){this.tokens=tokens;}
 public Optional<String> email(String header){
  try { if(header==null||!header.startsWith("Bearer ")) return Optional.empty();
   return Optional.ofNullable(Jwts.parser().verifyWith(tokens.getSigningKey()).build()
    .parseSignedClaims(header.substring(7)).getPayload().getSubject());
  } catch(Exception ex){return Optional.empty();}
 }
 public Optional<String> role(String header){
  try { if(header==null||!header.startsWith("Bearer ")) return Optional.empty();
   Object role=Jwts.parser().verifyWith(tokens.getSigningKey()).build()
    .parseSignedClaims(header.substring(7)).getPayload().get("role");
   return Optional.ofNullable(role).map(Object::toString);
  } catch(Exception ex){return Optional.empty();}
 }
}
