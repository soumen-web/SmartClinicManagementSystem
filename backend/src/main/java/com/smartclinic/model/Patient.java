package com.smartclinic.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity @Table(name="patients")
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id",nullable=false,unique=true) private User user;
 @NotBlank @Column(name="full_name",nullable=false,length=120) private String fullName;
 @Email @NotBlank @Column(nullable=false,unique=true,length=160) private String email;
 @Column(unique=true,length=20) private String phone;
 private LocalDate dateOfBirth; private String gender;
 public Long getId(){return id;} public User getUser(){return user;} public void setUser(User v){user=v;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public LocalDate getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(LocalDate v){dateOfBirth=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
}
