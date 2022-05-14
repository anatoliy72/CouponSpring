package com.banhap.couponSpring.model;

import com.banhap.couponSpring.beans.Client.Client;
import com.banhap.couponSpring.beans.Coupon.Coupon;
import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "companies")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Company implements Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @OneToMany(mappedBy = "companyId", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    @Singular
    @ToString.Exclude
    List<Coupon> coupons = new ArrayList<>();

}


