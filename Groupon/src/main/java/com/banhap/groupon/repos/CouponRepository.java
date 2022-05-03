package com.banhap.groupon.repos;

import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Integer> {

    boolean existsByCompanyIdAndTitle(int companyId, String title);
    List<Coupon> findByCompanyId(int companyId);
    List<Coupon> findByCompanyIdAndCategory(int companyId, Category category);

    List<Coupon> findByCompanyIdAndPriceLessThanEqual(int companyId, double amount);

    @Transactional
    @Modifying
    @Query(value ="DELETE FROM groupons.coupons WHERE company_id = :companyId AND id > 0;", nativeQuery = true)
    void deleteCouponsByCompanyId(@Param("companyId") int companyId);

    @Transactional
    @Modifying
    @Query(value ="DELETE FROM groupons.coupons WHERE id > 0 AND end_date <= current_date();", nativeQuery = true)
    void deleteExpiredCoupons();


}
