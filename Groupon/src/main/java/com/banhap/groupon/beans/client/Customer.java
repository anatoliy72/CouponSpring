package com.banhap.groupon.beans.Client;

import com.banhap.groupon.beans.Coupon.Coupon;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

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
    private String email;
    private String password;

    @ManyToMany(cascade = CascadeType.REMOVE)
    @Singular
    @ToString.Exclude
    private List<Coupon> coupons = new ArrayList<>();
}
