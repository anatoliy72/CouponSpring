package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Company;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.ErrMessage;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImp extends ClientService implements CompanyService{

    @Override
    public void addCoupon(int companyId, Coupon coupon) throws GrouponGenerateException {

        if (couponRepository.existsByCompanyIdAndTitle(companyId, coupon.getTitle())){
            throw new GrouponGenerateException(ErrMessage.COUPON_ALREADY_EXISTS);
        }
        couponRepository.save(coupon);

    }

    @Override
    public void updateCoupon(int companyId, Coupon coupon) {

        couponRepository.saveAndFlush(coupon);
    }

    @Override
    public void deleteCoupon(int couponId) {

            couponRepository.deleteById(couponId);
    }

    @Override
    public List<Coupon> getCompanyCoupons(int companyId) {

        return couponRepository.findByCompanyId(companyId);
    }

    @Override
    public List<Coupon> getCompanyCouponsByCategory(int companyId, Category category) {

        return  couponRepository.findByCompanyIdAndCategory(companyId, category);
    }

    @Override
    public List<Coupon> getCompanyCouponsByPrice(int companyId, double maxPrice) {

        return couponRepository.findByCompanyIdAndPriceLessThanEqual(companyId, maxPrice);
    }

    @Override
    public Optional<Company> getCompanyDetails(int companyId) {

        return companyRepository.findById(companyId);
    }

    @Override
    public boolean existsByEmailAndPassword(String email, String password) {
        return companyRepository.existsByEmailAndPassword(email, password);
    }
}
