package com.banhap.couponSpring.services;

import com.banhap.couponSpring.enums.CategoryEnum;
import com.banhap.couponSpring.model.Company;
import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.exception.ErrMessage;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyServiceImp extends ClientService implements CompanyService{



    @Override
    public void addCoupon(int companyId, Coupon coupon) throws CouponGenerateException {

        if (couponRepository.existsByCompanyIdAndTitle(companyId, coupon.getTitle())) {
            throw new CouponGenerateException(ErrMessage.COUPON_ALREADY_EXISTS);
        }
        couponRepository.save(coupon);
    }

    @Override
    public void updateCoupon(int companyId, Coupon coupon) throws CouponGenerateException {

        Coupon couponDb = getCoupon(coupon.getId());
        if (couponDb.getCompanyId() != companyId){
            throw new CouponGenerateException(ErrMessage.COMPANY_ID_UPDATE_ERROR);
        }
        if (couponDb.getId() != coupon.getId()) {
            throw new CouponGenerateException(ErrMessage.ID_UPDATE);
        }
        if (companyId != couponDb.getCompanyId()) {
            throw new CouponGenerateException(ErrMessage.UPDATE_COMPANY_ID);
        }
        couponRepository.saveAndFlush(coupon);
    }


    @Override
    public void deleteCoupon(int companyId, int couponId) throws CouponGenerateException {
        Coupon couponDb = getCoupon(couponId);

        if (couponDb.getCompanyId() != companyId){
            throw new CouponGenerateException(ErrMessage.COMPANY_ID_UPDATE_ERROR);
        }

        try{
            companyRepository.deleteHistoryPurchasedCouponsByCompanyId(companyId);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        try {
            couponRepository.deleteById(couponId);
        }catch (Exception e){
            throw new CouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }
    }

    @Override
    public List<Coupon> getCompanyCoupons(int companyId) throws CouponGenerateException {
        try{
            return couponRepository.findByCompanyId(companyId);
        }catch (Exception e){
            System.out.println(e.getMessage());
            throw new CouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }

    }

    @Override
    public List<Coupon> getCompanyCouponsByCategory(int companyId, CategoryEnum category) throws CouponGenerateException {
        try{
            return couponRepository.findByCompanyIdAndCategory(companyId, category);
        }catch (Exception exception) {
            throw new CouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }
    }

    @Override
    public List<Coupon> getCompanyCouponsByPrice(int companyId, double maxPrice) throws CouponGenerateException {
        try{
            return couponRepository.findByCompanyIdAndPriceLessThanEqual(companyId, maxPrice);
        }catch (Exception e){
            System.out.println(e.getMessage());
            throw new CouponGenerateException(ErrMessage.GLOBAL_EXCEPTION);
        }

    }

    @Override
    public Optional<Company> getCompanyDetails(int companyId) {
        return companyRepository.findById(companyId);
    }

    @Override
    public boolean existsByEmailAndPassword(String email, String password) {
        return companyRepository.existsByEmailAndPassword(email, password);
    }

    @Override
    public Optional<Company> findByEmail(String email) {
        return companyRepository.findByEmail(email);
    }

    @Override
    public BCryptPasswordEncoder getPasswordEncoder() {
        return passwordEncoder();
    }

    private Coupon getCoupon(int couponId) throws CouponGenerateException {
        Coupon couponDb = couponRepository.findById(couponId)
                .orElseThrow(() -> new CouponGenerateException(ErrMessage.ID_NOT_FOUND));
        return couponDb;
    }

    @Override
    public Optional<Company> login(String email, String password) throws CouponGenerateException {
        String encodedPassword  = passwordEncoder().encode(password);
        System.out.println("Password encoded " + encodedPassword );
        Company company = this.companyRepository.findByEmail(email).orElseThrow(() -> new CouponGenerateException(ErrMessage.LOGIN_ERROR));
        if (passwordEncoder().matches(password, company.getPassword())){
            System.out.println("password matched");
            return  Optional.ofNullable(company);
        }else {
            throw new CouponGenerateException(ErrMessage.PASSWORD_IS_NOT_CORRECT);
        }
    }
}
