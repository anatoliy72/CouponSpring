package com.banhap.couponSpring.repository;

import com.banhap.couponSpring.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Integer> {

    Optional<Company> findByName(String name);

    boolean existsByEmail(String email);
    boolean existsByPassword (String password);
    boolean existsByName(String name);
    boolean existsByIdAndName(int companyId, String companyName);
    boolean existsByEmailAndPassword(String email, String password);
    // deprecated
    Optional<Company> findByEmailAndPassword(String email, String password);
    Optional<Company> findByEmail(String email);
    @Transactional
    @Modifying
    @Query(value = "DELETE FROM groupons.customers_coupons cc " +
            "WHERE EXISTS(SELECT 1 FROM groupons.coupons c " +
            "WHERE c.company_id = :companyId AND c.id = cc.coupons_id) " +
            "AND cc.customer_id > 0", nativeQuery = true)
    void deleteHistoryPurchasedCouponsByCompanyId(@Param("companyId") int companyId);

}
