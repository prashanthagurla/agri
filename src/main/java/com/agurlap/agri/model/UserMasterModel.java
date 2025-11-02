package com.agurlap.agri.model;

import com.agurlap.agri.enums.RoleEnum;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class UserMasterModel {
    @Id
    private String contact;

    private String name;

    private String password;

    @Enumerated(EnumType.STRING)
    private RoleEnum role;

    private String token;

    private LocalDateTime createdAt;

    private LocalDateTime lastActive;

    private String email;

    public UserMasterModel() {
    }

    public UserMasterModel(String phoneNumber, String name, String password, RoleEnum role, String token, LocalDateTime createdAt, LocalDateTime lastActive,String email) {
        this.contact = phoneNumber;
        this.name = name;
        this.password = password;
        this.role = role;
        this.token = token;
        this.createdAt = createdAt;
        this.lastActive = lastActive;
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public RoleEnum getRole() {
        return role;
    }

    public void setRole(RoleEnum role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastActive() {
        return lastActive;
    }

    public void setLastActive(LocalDateTime lastActive) {
        this.lastActive = lastActive;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
