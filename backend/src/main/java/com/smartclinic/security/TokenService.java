package com.smartclinic.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class TokenService {
 @Value("${app.jwt.secret}") private String secret;
 @Value("${app.jwt.expiration-ms:86400000}") private long expirationMs;
 public String generateToken(String email, String role) {
   Date now=new Date();
   return Jwts.builder().subject(email).claim("role",role).issuedAt(now)
     .expiration(new Date(now.getTime()+expirationMs)).signWith(getSigningKey()).compact();
 }
 public SecretKey getSigningKey() {
   byte[] key=secret.getBytes(StandardCharsets.UTF_8);
   if(key.length<32) throw new IllegalStateException("JWT secret must be at least 32 bytes");
   return Keys.hmacShaKeyFor(key);
 }
}
