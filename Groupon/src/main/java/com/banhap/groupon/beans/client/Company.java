package com.banhap.groupon.beans.Client;

import com.banhap.groupon.beans.Coupon.Coupon;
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
public class Company implements Client{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private String password;

    //@OneToMany
    //@Singular
    //List<Coupon> coupons = new ArrayList<>();
}
