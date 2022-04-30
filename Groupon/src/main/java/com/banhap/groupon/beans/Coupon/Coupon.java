package com.banhap.groupon.beans.Coupon;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Enums.Category;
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
    Category category;
    @ManyToOne
    //@JoinColumn(name = "company_id")
    Company company;
    //private int companyId;
    //@Enumerated(EnumType.ORDINAL)
    //private Category category;
    private double amount;
    private String title;
    private String description;
    double price;
    LocalDate startDate;
    LocalDate endDate;
    private String image;

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }


}
