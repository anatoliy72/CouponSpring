package com.banhap.couponSpring.services;

import com.banhap.couponSpring.beans.Client.Client;
import com.banhap.couponSpring.model.Customer;

import com.banhap.couponSpring.beans.Coupon.Coupon;
import com.banhap.couponSpring.exception.ErrMessage;
import com.banhap.couponSpring.exception.CouponGenerateException;
import com.banhap.couponSpring.enums.CategoryEnum;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import validator.CustomerValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@NoArgsConstructor
//@AllArgsConstructor
@Builder
@Data
public class CustomerServiceImp extends ClientService implements CustomerService{


    @Override
    public void purchaseCoupon(int customerId, Coupon coupon) throws CouponGenerateException {

        Customer customer = this.customerRepository.getById(customerId);
        List<Coupon> couponList = customer.getCoupons();

        if (couponList.equals(coupon)){
            throw new CouponGenerateException(ErrMessage.COUPON_ALREADY_EXISTS);
        }
        if (coupon.getAmount() == 0){
            throw new CouponGenerateException(ErrMessage.COUPON_AMOUNT_ZERO);
        }
            if (coupon.getEndDate().isBefore(LocalDate.now())){
            throw new CouponGenerateException(ErrMessage.COUPON_EXPIRED_DATE);
        }
        coupon.setAmount(coupon.getAmount() - 1);
        this.couponRepository.save(coupon);
        couponList.add(coupon);
        customer.setCoupons(couponList);
        this.customerRepository.save(customer);
    }

    @Override
    public List<Coupon> getCustomerCoupon(int customerId) throws CouponGenerateException {
        try{
            return this.customerRepository.getById(customerId).getCoupons();
        }catch (Exception exception){
            throw new CouponGenerateException(ErrMessage.COUPONS_NOT_FOUND);
        }

    }

    @Override
    public List<Coupon> getCustomerCoupon(int customerId, CategoryEnum category) throws CouponGenerateException {
        try {
            return this.customerRepository.getById(customerId)
                    .getCoupons().stream()
                    .filter(coupon -> coupon.getCategory().name().equals(category.name())).collect(Collectors.toList());
        }catch (Exception e){
            throw  new CouponGenerateException(ErrMessage.COUPONS_NOT_FOUND);
        }
    }

    @Override
    public List<Coupon> getCustomerCoupon(int customerId, double maxPrice) throws CouponGenerateException {
        try{
            return this.customerRepository.getById(customerId).getCoupons().stream().filter(coupon -> coupon.getPrice() <= maxPrice).collect(Collectors.toList());
        }catch (Exception e){
            throw new CouponGenerateException(ErrMessage.COUPONS_NOT_FOUND);
        }
    }

    @Override
    public Optional<Customer> getCustomerDetails(int customerId) throws CouponGenerateException {
        return Optional.ofNullable(this.customerRepository.findById(customerId).orElseThrow(() -> new CouponGenerateException(ErrMessage.ID_NOT_FOUND)));
    }

    @Override
    public Optional<Customer> findByEmail(String email) throws CouponGenerateException {
        return this.customerRepository.findByEmail(email);
    }

    @Override
    public boolean existsByEmailAndPassword(String email, String password) {

        return this.customerRepository.existsByEmailAndPassword(email, passwordEncoder().encode(password));
    }

    @Override
    public BCryptPasswordEncoder getPasswordEncoder() {
        return passwordEncoder();
    }

    @Override
    public Optional<Customer> login(String email, String password) throws CouponGenerateException {
        String encodedPassword  = passwordEncoder().encode(password);
        System.out.println("Password encoded " + encodedPassword );
        Customer customer = this.customerRepository.findByEmail(email).orElseThrow(() -> new CouponGenerateException(ErrMessage.LOGIN_ERROR));
        if (passwordEncoder().matches(password, customer.getPassword())){
            System.out.println("password matched");
            return  Optional.ofNullable(customer);
        }else {
            throw new CouponGenerateException(ErrMessage.PASSWORD_IS_NOT_CORRECT);
        }

    }
}
