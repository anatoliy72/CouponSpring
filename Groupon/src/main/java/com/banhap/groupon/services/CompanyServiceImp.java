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

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Service
public class CompanyServiceImp extends ClientService implements CompanyService{


    private int companyId;

    @Override
    public void addCoupon(Coupon coupon) throws GrouponGenerateException {

        //Company company = this.companyRepository.getById(companyId);
        //List<Coupon> couponList = company.getCoupons();
        if (couponRepository.existsByCompanyIdAndTitle(companyId, coupon.getTitle())){
            throw new GrouponGenerateException(ErrMessage.COUPON_ALREADY_EXISTS);
        }
        //couponList.add(coupon);
        //company.setCoupons(couponList);
        couponRepository.save(coupon);
        //companyRepository.save(company);
    }

    @Override
    public void updateCoupon(Coupon coupon) {
        couponRepository.saveAndFlush(coupon);
    }

    @Override
    public void deleteCoupon(int couponId) {
        //Company company = this.companyRepository.findById(companyId).get();
        //Coupon coupon = (Coupon) company.getCoupons().stream().filter(c -> c.getId()== couponId);
        couponRepository.deleteById(couponId);
        //company.getCoupons().remove(coupon);
        //companyRepository.save(company);
    }

    @Override
    public List<Coupon> getCompanyCoupons() {

        return couponRepository.findByCompanyId(this.companyId);
    }

    @Override
    public List<Coupon> getCompanyCouponsByCategory(Category category) {
        return  couponRepository.findByCompanyIdAndCategory(this.companyId, category);
    }

    @Override
    public List<Coupon> getCompanyCoupons(double maxPrice) {

        return couponRepository.findByCompanyIdAndPriceLessThanEqual(this.companyId, maxPrice);
    }

    @Override
    public Optional<Company> getCompanyDetails() {
        return companyRepository.findById(this.companyId);
    }
}
