package com.banhap.groupon.repos;

import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Integer> {

    boolean existsByCompanyIdAndTitle(int companyId, String title);
    List<Coupon> findByCompanyId(int companyId);
    List<Coupon> findByCompanyIdAndCategory(int companyId, Category category);

    List<Coupon> findByCompanyIdAndPriceLessThanEqual(int companyId, double amount);


    @Query(value ="delete from groupons.coupons where company_id = ? and id > 0", nativeQuery = true)
    void deleteCouponsByCompanyId(int companyId);
}
