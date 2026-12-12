package com.example.ecommerce.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String role = "USER";
    private String storeName;
    private String address;

    @Column(nullable = true)
    private String panNo;

    @Column(nullable = true)
    private String gstNo;

    @Column(name = "state_name", nullable = true)
    private String state_name;

    @Column(name = "state_code", nullable = true)
    private String state_code;

    @Column(name = "district_name", nullable = true)
    private String district_name;

    @Column(name = "district_code", nullable = true)
    private String district_code;


    public User() {
    }

    public User(Long id, String username, String password, String role, String storeName, String address, String panNo, String gstNo, String state_name, String state_code, String district_name, String district_code) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.storeName = storeName;
        this.address = address;
        this.panNo = panNo;
        this.gstNo = gstNo;
        this.state_name = state_name;
        this.state_code = state_code;
        this.district_name = district_name;
        this.district_code = district_code;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPanNo() {
        return panNo;
    }

    public void setPanNo(String panNo) {
        this.panNo = panNo;
    }

    public String getGstNo() {
        return gstNo;
    }

    public void setGstNo(String gstNo) {
        this.gstNo = gstNo;
    }

    public String getState_name() {
        return state_name;
    }

    public void setState_name(String state_name) {
        this.state_name = state_name;
    }

    public String getState_code() {
        return state_code;
    }

    public void setState_code(String state_code) {
        this.state_code = state_code;
    }

    public String getDistrict_name() {
        return district_name;
    }

    public void setDistrict_name(String district_name) {
        this.district_name = district_name;
    }

    public String getDistrict_code() {
        return district_code;
    }

    public void setDistrict_code(String district_code) {
        this.district_code = district_code;
    }
}
