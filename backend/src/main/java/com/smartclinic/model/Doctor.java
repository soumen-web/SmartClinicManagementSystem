package com.smartclinic.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="doctors")
public class Doctor {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;

    @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id", nullable=false, unique=true)
    private User user;

    @NotBlank @Column(name="full_name", nullable=false, length=120) private String fullName;
    @NotBlank @Column(nullable=false, length=100) private String specialty;
    @Column(length=20) private String phone;
    @NotNull @DecimalMin("0.0") @Column(name="consultation_fee", nullable=false) private BigDecimal consultationFee = BigDecimal.ZERO;

    @ElementCollection
    @CollectionTable(name="doctor_available_times", joinColumns=@JoinColumn(name="doctor_id"))
    @Column(name="available_time", nullable=false)
    private List<String> availableTimes = new ArrayList<>();

    private boolean active = true;
    public Long getId(){return id;} public User getUser(){return user;} public void setUser(User v){user=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getSpecialty(){return specialty;} public void setSpecialty(String v){specialty=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public BigDecimal getConsultationFee(){return consultationFee;} public void setConsultationFee(BigDecimal v){consultationFee=v;}
    public List<String> getAvailableTimes(){return availableTimes;} public void setAvailableTimes(List<String> v){availableTimes=v;}
    public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
