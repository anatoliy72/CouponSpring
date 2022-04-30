package com.banhap.groupon.repos;

import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    @Query(value = "delete from groupons.customers_coupons cc " +
            "where exists(select 1 from groupons.coupons c " +
                          "where c.company_id = ? and c.id = cc.coupons_id) " +
                          "and cc.coupons_id > 0", nativeQuery = true)
    void deleteHistoryPurchasedCouponsByCompanyId(int companyId);

    @Query(value ="delete from groupons.customers_coupons cc " +
                  "where cc.customer_id = ? and cc.coupons_id > 0;", nativeQuery = true)
    void deleteHistoryPurchasedCouponsByCustomerId(int customerId);

    boolean existsByEmail(String customerEmail);
    boolean existsByIdAndEmail(int id, String customerEmail);

    Optional<Customer> findByEmail(String customerEmail);


}
