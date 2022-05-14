package com.banhap.couponSpring.repository;

import com.banhap.couponSpring.beans.Client.Client;
import com.banhap.couponSpring.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    @Transactional
    @Modifying
    @Query(value ="DELETE FROM groupons.customers_coupons cc " +
                  "where cc.customer_id = :customerId and cc.coupons_id > 0;", nativeQuery = true)
    void deleteHistoryPurchasedCouponsByCustomerId(@Param("customerId") int customerId);

    boolean existsByEmail(String customerEmail);
    boolean existsByIdAndEmail(int id, String customerEmail);
    boolean existsByEmailAndPassword(String email, String password);



    Optional<Customer> findByEmail(String customerEmail);
    Optional<Customer> findByEmailAndPassword(String email, String password);


}
