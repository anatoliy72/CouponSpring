package com.banhap.couponSpring.beans.Coupon;

import com.banhap.couponSpring.enums.CategoryEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "coupons")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Coupon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Enumerated(EnumType.STRING)
    CategoryEnum category;
    private int companyId;
    private double amount;
    private String title;
    private String description;
    double price;
    LocalDate startDate;
    LocalDate endDate;
    private String image;
}
