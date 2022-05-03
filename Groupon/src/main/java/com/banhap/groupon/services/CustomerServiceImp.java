package com.banhap.groupon.services;

import com.banhap.groupon.beans.Client.Customer;
import com.banhap.groupon.beans.Coupon.Coupon;
import com.banhap.groupon.beans.Enums.Category;
import com.banhap.groupon.exceptions.ErrMessage;
import com.banhap.groupon.exceptions.GrouponGenerateException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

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
    public void purchaseCoupon(int customerId, Coupon coupon) throws GrouponGenerateException {

        Customer customer = this.customerRepository.getById(customerId);
        List<Coupon> couponList = customer.getCoupons();

        if (couponList.equals(coupon)){
            throw new GrouponGenerateException(ErrMessage.COUPON_ALREADY_EXISTS);
        }
        if (coupon.getAmount() == 0){
            throw new GrouponGenerateException(ErrMessage.COUPON_AMOUNT_ZERO);
        }
            if (coupon.getEndDate().isBefore(LocalDate.now())){
            throw new GrouponGenerateException(ErrMessage.COUPON_EXPIRED_DATE);
        }
        coupon.setAmount(coupon.getAmount() - 1);
        this.couponRepository.save(coupon);
        couponList.add(coupon);
        customer.setCoupons(couponList);
        this.customerRepository.save(customer);
    }

    @Override
    public List<Coupon> getCustomerCoupon(int customerId) {
        return this.customerRepository.getById(customerId).getCoupons();
    }

    @Override
    public List<Coupon> getCustomerCoupon(int customerId, Category category) {
        return this.customerRepository.getById(customerId).getCoupons().stream().filter(coupon -> coupon.getCategory().name().equals(category.name())).collect(Collectors.toList());
    }

    @Override
    public List<Coupon> getCustomerCoupon(int customerId, double maxPrice) {
        return this.customerRepository.getById(customerId).getCoupons().stream().filter(coupon -> coupon.getPrice() <= maxPrice).collect(Collectors.toList());

    }

    @Override
    public Optional<Customer> getCustomerDetails(int customerId) throws GrouponGenerateException {
        return Optional.ofNullable(this.customerRepository.findById(customerId).orElseThrow(() -> new GrouponGenerateException(ErrMessage.ID_NOT_FOUND)));
    }

    @Override
    public boolean existsByEmailAndPassword(String email, String password) {
        return this.customerRepository.existsByEmailAndPassword(email, password);
    }
}
