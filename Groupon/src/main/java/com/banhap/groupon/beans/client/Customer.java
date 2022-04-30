package com.banhap.groupon.beans.Client;

import com.banhap.groupon.beans.Coupon.Coupon;
import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Customer implements Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    //@Column(nullable = false, unique = true)
    private String email;
    private String password;

    @ManyToMany
    @Singular
    private List<Coupon> coupons = new ArrayList<>();
}
