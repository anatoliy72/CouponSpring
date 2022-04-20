package dao.Coupon;

public class CouponExpiredException extends Exception {
    public CouponExpiredException(String message) {
        super(message);
    }
}
