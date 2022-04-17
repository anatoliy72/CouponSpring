package com.bnhap.groupon.beans.Coupon;

import com.bnhap.groupon.beans.Client.Customer;

public class CustomerCoupon {

    int couponId ;
    int customerId ;

    public CustomerCoupon(int customerId, int couponId) {
        this.couponId = couponId;
        this.customerId = customerId;
    }

    public int getCouponId() {
        return couponId;
    }

    public void setCouponId(int couponId) {
        this.couponId = couponId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    @Override
    public String toString() {
        return "CustomerCoupon{" +
                "couponId=" + couponId +
                ", customerId=" + customerId +
                '}';
    }
}
