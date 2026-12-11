package com.example.ecommerce.Model;


import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customer_id;
    private String customer_name;
    private String address;
    private String gst_no;
    private String pan_no;
    private String state_name;
    private String state_code;
    private String district_name;
    private String district_code;

    @Column(nullable = false)
    private String status = "ACTIVE";

    public Customer(){}

    public Customer(Long customer_id, String customer_name, String address, String gst_no, String pan_no, String state_name, String state_code, String district_name, String district_code) {
        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.address = address;
        this.gst_no = gst_no;
        this.pan_no = pan_no;
        this.state_name = state_name;
        this.state_code = state_code;
        this.district_name = district_name;
        this.district_code = district_code;
        this.status = "ACTIVE";
    }

    public Long getCustomer_ID() {
        return customer_id;
    }

    public void setCustomer_ID(Long customer_ID) {
        customer_id = customer_ID;
    }

    public String getCustomer_Name() {
        return customer_name;
    }

    public void setCustomer_Name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGst_No() {
        return gst_no;
    }

    public void setGst_No(String gst_no) {
        this.gst_no = gst_no;
    }

    public String getPan_no() {
        return pan_no;
    }

    public void setPan_no(String pan_no) {
        this.pan_no = pan_no;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
