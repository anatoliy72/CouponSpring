package com.bnhap.groupon.beans.Client;


import com.bnhap.groupon.beans.Coupon.Coupon;

import java.util.ArrayList;
import java.util.List;

public class Customer implements Client {

    int id;
    String firstName, lastName, email, password = "";
    List<Coupon> couponList = new ArrayList<>();

    public Customer(String firstName, String lastName, String email, String password, List<Coupon> couponList) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.couponList = couponList;
    }
    public Customer(int id, String firstName, String lastName, String email, String password, List<Coupon> couponList) {
        this(firstName, lastName, email, password, couponList);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Coupon> getCouponList() {
        return couponList;
    }

    public void setCouponList(List<Coupon> couponList) {
        this.couponList = couponList;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", couponList=" + couponList +
                '}';
    }
}
