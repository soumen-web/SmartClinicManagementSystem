package com.smartclinic.model;

import jakarta.persistence.*;

@Entity @Table(name="users")
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=160) private String email;
    @Column(name="password_hash", nullable=false, length=100) private String passwordHash;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
    private boolean active = true;
    public enum Role { ADMIN, DOCTOR, PATIENT }
    public Long getId(){return id;} public String getEmail(){return email;}
    public void setEmail(String v){email=v;} public String getPasswordHash(){return passwordHash;}
    public void setPasswordHash(String v){passwordHash=v;} public Role getRole(){return role;}
    public void setRole(Role v){role=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
