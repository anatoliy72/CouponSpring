package com.banhap.groupon.repos;

import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    @Transactional
    @Modifying
    @Query(value = "DELETE FROM groupons.customers_coupons cc " +
            "WHERE EXISTS(SELECT 1 FROM groupons.coupons c " +
                          "WHERE c.company_id = :companyId AND c.id = cc.coupons_id) " +
                          "AND cc.customer_id > 0", nativeQuery = true)
    void deleteHistoryPurchasedCouponsByCompanyId(@Param("companyId") int companyId);

    @Transactional
    @Modifying
    @Query(value ="DELETE FROM groupons.customers_coupons cc " +
                  "where cc.customer_id = :customerId and cc.coupons_id > 0;", nativeQuery = true)
    void deleteHistoryPurchasedCouponsByCustomerId(@Param("customerId") int customerId);

    boolean existsByEmail(String customerEmail);
    boolean existsByIdAndEmail(int id, String customerEmail);
    boolean existsByEmailAndPassword(String email, String password);


    Optional<Customer> findByEmail(String customerEmail);


}
